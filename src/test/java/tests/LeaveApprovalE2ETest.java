package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class LeaveApprovalE2ETest extends BaseTest {

    @Test(description = "Scenario 2 - Leave Approval Workflow")
    public void testLeaveApprovalWorkflow() {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        LeavePage leavePage = new LeavePage(driver);
        LeaveListPage leaveListPage = new LeaveListPage(driver);
        MyLeavePage myLeavePage = new MyLeavePage(driver);

        // 1. Login and Apply Leave
        loginPage.login("Admin", "admin123");
        dashboardPage.navigateToLeave();
        leavePage.clickApplyTab();
        leavePage.applyLeave("CAN - Personal", "2026-11-20", "2026-11-21", "Approval Workflow Test");

        // 2. Logout
        dashboardPage.logout();

        // 3. Login again to approve
        loginPage.login("Admin", "admin123");
        dashboardPage.navigateToLeave();
        leaveListPage.clickLeaveListTab();
        leaveListPage.approveFirstLeave();

        // 4. Logout
        dashboardPage.logout();

        // 5. Login again to verify status
        loginPage.login("Admin", "admin123");
        dashboardPage.navigateToLeave();
        myLeavePage.clickMyLeaveTab();

        String status = myLeavePage.getFirstLeaveStatus();
        Assert.assertTrue(status.contains("Approved"), "Leave status should be Approved but was: " + status);
    }
}
