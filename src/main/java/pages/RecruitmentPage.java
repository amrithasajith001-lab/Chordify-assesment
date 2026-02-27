package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RecruitmentPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//button[contains(., 'Add')]")
    private WebElement addButton;

    @FindBy(name = "firstName")
    private WebElement firstNameInput;

    @FindBy(name = "lastName")
    private WebElement lastNameInput;

    @FindBy(xpath = "//label[text()='Email']/../following-sibling::div//input")
    private WebElement emailInput;

    @FindBy(css = "button[type='submit']")
    private WebElement saveButton;

    @FindBy(xpath = "//label[text()='Candidate Name']/../following-sibling::div//input")
    private WebElement candidateNameSearch;

    @FindBy(css = "button[type='submit']")
    private WebElement searchButton;
    
    @FindBy(xpath = "//div[@class='oxd-table-card'][1]//div[@role='cell'][3]")
    private WebElement firstResultName;

    public RecruitmentPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void clickAddButton() {
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }

    public void addCandidate(String firstName, String lastName, String email) {
        wait.until(ExpectedConditions.visibilityOf(firstNameInput)).sendKeys(firstName);
        lastNameInput.sendKeys(lastName);
        emailInput.sendKeys(email);
        saveButton.click();
    }

    public void searchCandidate(String name) {
        wait.until(ExpectedConditions.visibilityOf(candidateNameSearch)).sendKeys(name);
        searchButton.click();
    }

    public String getFirstResultName() {
        wait.until(ExpectedConditions.visibilityOf(firstResultName));
        return firstResultName.getText();
    }
}
