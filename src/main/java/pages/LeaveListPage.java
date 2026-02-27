package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LeaveListPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//a[text()='Leave List']")
    private WebElement leaveListTab;

    @FindBy(xpath = "//div[@class='oxd-table-card'][1]//button[text()=' Approve ']")
    private WebElement firstApproveButton;

    public LeaveListPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void clickLeaveListTab() {
        wait.until(ExpectedConditions.elementToBeClickable(leaveListTab)).click();
    }

    public void approveFirstLeave() {
        wait.until(ExpectedConditions.elementToBeClickable(firstApproveButton)).click();
    }
}
