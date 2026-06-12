package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators using @FindBy annotation

    @FindBy(name = "user-name")
    private WebElement emailInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(name = "login-button")
    private WebElement loginButton;

    @FindBy(xpath = "//button[@aria-label='Toggle password visibility']")
    private WebElement passwordToggleButton;

    @FindBy(name = "rememberMe")
    private WebElement rememberMeCheckbox;

    @FindBy(xpath = "//a[contains(text(), 'Forgot Password')]")
    private WebElement forgotPasswordLink;

    @FindBy(xpath = "//a[contains(text(), 'Sign Up')]")
    private WebElement signUpLink;

    @FindBy(css = ".error-message")
    private WebElement errorMessage;

    @FindBy(css = ".success-message")
    private WebElement successMessage;

    @FindBy(css = ".loading-spinner")
    private WebElement loadingSpinner;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // Methods
    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOf(emailInput));
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(passwordInput));
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
    }

    public void clickPasswordToggle() {
        passwordToggleButton.click();
    }

    public void checkRememberMe() {
        if (!rememberMeCheckbox.isSelected()) {
            rememberMeCheckbox.click();
        }
    }

    public void clickForgotPassword() {
        forgotPasswordLink.click();
    }

    public void clickSignUp() {
        signUpLink.click();
    }

    public String getErrorMessage() {
        wait.until(ExpectedConditions.visibilityOf(errorMessage));
        return errorMessage.getText();
    }

    public String getSuccessMessage() {
        wait.until(ExpectedConditions.visibilityOf(successMessage));
        return successMessage.getText();
    }

    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getEmailInputValue() {
        return emailInput.getAttribute("value");
    }

    public String getPasswordFieldType() {
        return passwordInput.getAttribute("type");
    }

    public boolean isLoginButtonEnabled() {
        return loginButton.isEnabled();
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    public void waitForLoadingToComplete() {
        wait.until(ExpectedConditions.invisibilityOf(loadingSpinner));
    }

    public boolean isEmailFieldHighlighted() {
        String borderColor = emailInput.getCssValue("border-color");
        return borderColor.contains("255, 0, 0"); // Red color
    }
}