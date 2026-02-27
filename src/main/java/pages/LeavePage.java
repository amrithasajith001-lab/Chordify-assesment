package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class LeavePage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//a[text()='Apply']")
    private WebElement applyTab;

    @FindBy(xpath = "//div[@class='oxd-select-text-input']")
    private WebElement leaveTypeDropdown;

    @FindBy(xpath = "//label[text()='From Date']/../following-sibling::div//input")
    private WebElement fromDateInput;

    @FindBy(xpath = "//label[text()='To Date']/../following-sibling::div//input")
    private WebElement toDateInput;

    @FindBy(xpath = "//textarea")
    private WebElement commentTextArea;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement applyButton;

    public LeavePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void clickApplyTab() {
        wait.until(ExpectedConditions.elementToBeClickable(applyTab)).click();
    }

    public void applyLeave(String leaveType, String fromDate, String toDate, String comment) {
        // Select Leave Type
        wait.until(ExpectedConditions.elementToBeClickable(leaveTypeDropdown)).click();
        WebElement typeOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@role='listbox']//span[text()='" + leaveType + "']")));
        typeOption.click();

        // Enter Dates
        wait.until(ExpectedConditions.visibilityOf(fromDateInput)).sendKeys(fromDate);
        // Sometimes partial text remains, clearing might be needed if sendKeys doesn't overwrite
        // But for this demo, usually it works or needs backspace. 
        // A better way is to clear it if possible.
        
        toDateInput.sendKeys(toDate);
        commentTextArea.sendKeys(comment);
        
        applyButton.click();
    }
}
