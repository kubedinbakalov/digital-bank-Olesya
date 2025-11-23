package co.wedevx.digitalbank.automation.ui.pages;

import co.wedevx.digitalbank.automation.ui.models.NewCheckingAccountInfo;
import co.wedevx.digitalbank.automation.ui.utils.ConfigReader;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CreateCheckingPage extends BaseMenuPage {

    public CreateCheckingPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    @FindBy(id = "Standard Checking")
    private WebElement standardCheckingAccountTypeRadioButton;

    @FindBy(id = "Interest Checking")
    private WebElement interestCheckingAccountTypeRadioButton;

    @FindBy(id = "Individual")
    private WebElement individualOwnershipTypeRadioButton;

    @FindBy(id = "Joint")
    private WebElement jointOwnershipTypeRadioButton;

    @FindBy(id = "name")
    private WebElement accountNameTxt;

    @FindBy(id = "openingBalance")
    private WebElement openingBalanceTxtBox;

    @FindBy(id = "newCheckingSubmit")
    private WebElement submitBtn;


    public void createNewChecking(List<NewCheckingAccountInfo> checkingAccountInfoList) {

        NewCheckingAccountInfo testData =
                checkingAccountInfoList.get(0);

        // User clicks on Checking → New Checking
        checkingMenu.click();
        newCheckingButton.click();

        // Verify correct URL
        String expectedUrl = ConfigReader.getPropertiesValue( "digitalbank.createnewcheckingurl");
        String actualUrl = driver.getCurrentUrl();
        assertEquals(expectedUrl, actualUrl, "New Checking button did not navigate to: " + expectedUrl);


        // Select account type
        String accountType = testData.getCheckingAccountType();

        if (accountType.equalsIgnoreCase("Standard Checking")) {
            standardCheckingAccountTypeRadioButton.click();
        } else if (accountType.equalsIgnoreCase("Interest Checking")) {
            interestCheckingAccountTypeRadioButton.click();
        } else {
            throw new NoSuchElementException(
                    "Invalid checking account type. Allowed: Standard Checking, Interest Checking."
            );
        }

        // Select ownership type
        String ownershipType = testData.getAccountOwnership();

        if (ownershipType.equalsIgnoreCase("Individual")) {
            individualOwnershipTypeRadioButton.click();
        } else if (ownershipType.equalsIgnoreCase("Joint")) {
            jointOwnershipTypeRadioButton.click();
        } else {
            throw new NoSuchElementException(
                    "Invalid ownership type. Allowed: Individual, Joint."
            );
        }

        // Fill in form
        accountNameTxt.sendKeys(testData.getAccountName());
        openingBalanceTxtBox.sendKeys(
                String.valueOf(testData.getInitialDepositAmount())
        );

        // Submit form
        submitBtn.click();
    }
}


//package co.wedevx.digitalbank.automation.ui.pages;
//
//import co.wedevx.digitalbank.automation.ui.models.NewCheckingAccountInfo;
//import co.wedevx.digitalbank.automation.ui.utils.ConfigReader;
//import org.openqa.selenium.NoSuchElementException;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//
//import java.util.List;
//
//import static co.wedevx.digitalbank.automation.ui.utils.Driver.getDriver;
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//public class CreateCheckingPage extends BaseMenuPage {
//
//    public CreateCheckingPage(WebDriver driver){
//        super(driver);
//    }
//    @FindBy(id="Standard Checking")
//    private WebElement standardCheckingAccountTypeRadioButton;
//
//    @FindBy(id="Interest Checking")
//    private WebElement interestCheckingAccountTypeRadioButton;
//
//    @FindBy(id="Individual")
//    private WebElement individualOwnershipTypeRadioButton;
//
//    @FindBy(id="Joint")
//    private WebElement jointOwnershipTypeRadioButton;
//
//    @FindBy(id="name")
//    private WebElement accountNameTxt;
//
//    @FindBy(id="openingBalance")
//    private WebElement openingBalanceTxtBox;
//
//    @FindBy(id="newCheckingSubmit")
//    private WebElement submitBtn;
//
//
//
//    public void createNewChecking(List<NewCheckingAccountInfo> checkingAccountInfoList){
//        NewCheckingAccountInfo testDataForOneCheckingAccount = checkingAccountInfoList.get(0);
//
//        //user clicks on checking button
//        checkingMenu.click();
//
//        //the user clicks on the new checking button
//        newCheckingButton.click();
//
//        assertEquals(ConfigReader.getPropertiesValue("digitalbank.createnewcheckingurl"), getDriver().getCurrentUrl(), "new Checking Button didn't take to the " + ConfigReader.getPropertiesValue("digitalbank.createnewcheckingurl"));
//
//        // the user selects the account type
//        if (testDataForOneCheckingAccount.getCheckingAccountType().equalsIgnoreCase("Standard Checking")) {
//            standardCheckingAccountTypeRadioButton.click();
//        }
//        else if (testDataForOneCheckingAccount.getCheckingAccountType().equalsIgnoreCase("Interest Checking")) {
//            interestCheckingAccountTypeRadioButton.click();
//        }
//        else {
//            throw new NoSuchElementException(
//                    "Invalid checking account type option provided. Only supports Standard Checking and Interest Checking"
//            );
//        }
//
//the user selects the ownership type
//        if (testDataForOneCheckingAccount.getAccountOwnership().equalsIgnoreCase("Individual")) {
//            individualOwnershipTypeRadioButton.click();
//        }
//        else if (testDataForOneCheckingAccount.getAccountOwnership().equalsIgnoreCase("Joint")) {
//            jointOwnershipTypeRadioButton.click();
//        }
//        else {
//            throw new NoSuchElementException(
//                    "Invalid ownership type option provided. Only supports Individual Checking and Joint Checking"
//            );
//        }
//
//
//        //the user names the account
//        accountNameTxt.sendKeys(testDataForOneCheckingAccount.getAccountName());
//
//        //the user makes the initial deposit
//        openingBalanceTxtBox.sendKeys(String.valueOf(testDataForOneCheckingAccount.getInitialDepositAmount()));
//
//        //the user clicks on the submit button
//        submitBtn.click();
//
//    }
//
//
//
//
//}
