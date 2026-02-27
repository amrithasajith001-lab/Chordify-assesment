package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LeavePage;
import pages.LoginPage;
import pages.MyLeavePage;

public class LeaveApplyE2ETest extends BaseTest {

    @Test(description = "Scenario 1 - Apply Leave End-to-End")
    public void testApplyLeave() {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        LeavePage leavePage = new LeavePage(driver);
        MyLeavePage myLeavePage = new MyLeavePage(driver);

        // Login
        loginPage.login("Admin", "admin123");

        // Navigate to Leave -> Apply
        dashboardPage.navigateToLeave();
        leavePage.clickApplyTab();

        // Apply Leave (Using CAN - Personal as requested)
        // Hardcoding dates for demo, but in real framework these could be dynamic
        leavePage.applyLeave("CAN - Personal", "2026-10-10", "2026-10-11", "Personal Leave Request");

        // Navigate to My Leave
        myLeavePage.clickMyLeaveTab();

        // Verify status
        String status = myLeavePage.getFirstLeaveStatus();
        Assert.assertTrue(status.contains("Pending Approval"), "Leave status should be Pending Approval but was: " + status);
    }
}
