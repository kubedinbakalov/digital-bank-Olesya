package co.wedevx.digitalbank.automation.ui.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

    public LoginPage(WebDriver driver){
        super(driver);
    }

    @FindBy(id = "username")
    private WebElement usernameTxtBox;

    @FindBy(id = "password")
    private WebElement passwordTxtBox;

    @FindBy(id = "remember-me")
    private WebElement rememberMeCheckBox;

    @FindBy(xpath = "//button")
    private WebElement submitBtn;

    @FindBy(xpath= "//a[contains(text(), 'Sign Up Here')]")
    private WebElement signUpHereLink;

    // action methods
    public void login(String username, String password){
        usernameTxtBox.sendKeys(username);
        passwordTxtBox.sendKeys(password);
        submitBtn.click();
    }

    public void setRememberMe(boolean remember) {
        if (remember && !rememberMeCheckBox.isSelected()) {
            rememberMeCheckBox.click();
        } else if (!remember && rememberMeCheckBox.isSelected()) {
            rememberMeCheckBox.click();
        }
    }

    public RegistrationPage goToSignUpPage() {
        signUpHereLink.click();
        return new RegistrationPage(driver);
    }

}
