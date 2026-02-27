package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MyLeavePage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//a[text()='My Leave']")
    private WebElement myLeaveTab;

    @FindBy(xpath = "//div[@class='oxd-table-card'][1]//div[@role='cell'][7]//div")
    private WebElement firstRecordStatus;

    public MyLeavePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void clickMyLeaveTab() {
        wait.until(ExpectedConditions.elementToBeClickable(myLeaveTab)).click();
    }

    public String getFirstLeaveStatus() {
        // Status is usually in the 6th or 7th column depending on headers. 
        // Based on research it's likely around 6 or 7.
        wait.until(ExpectedConditions.visibilityOf(firstRecordStatus));
        return firstRecordStatus.getText();
    }
}
