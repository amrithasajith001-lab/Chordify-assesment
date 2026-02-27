package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import pages.RecruitmentPage;

public class RecruitmentE2ETest extends BaseTest {

    @Test(description = "Scenario 3 - Recruitment End-to-End")
    public void testRecruitmentE2E() {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        RecruitmentPage recruitmentPage = new RecruitmentPage(driver);

        String firstName = "John";
        String lastName = "Doe" + System.currentTimeMillis(); // Unique name
        String email = "john.doe@example.com";

        // Login
        loginPage.login("Admin", "admin123");

        // Navigate to Recruitment
        dashboardPage.navigateToRecruitment();

        // Add Candidate
        recruitmentPage.clickAddButton();
        recruitmentPage.addCandidate(firstName, lastName, email);

        // Search Candidate
        dashboardPage.navigateToRecruitment(); // Go back to list
        recruitmentPage.searchCandidate(firstName + " " + lastName);

        // Verify result
        String resultName = recruitmentPage.getFirstResultName();
        Assert.assertTrue(resultName.contains(firstName) && resultName.contains(lastName), 
            "Candidate name " + firstName + " " + lastName + " should be in results but found: " + resultName);
    }
}
