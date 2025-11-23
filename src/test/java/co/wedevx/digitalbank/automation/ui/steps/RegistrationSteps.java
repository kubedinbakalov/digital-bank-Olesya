package co.wedevx.digitalbank.automation.ui.steps;

 // ✅ must match folder path

//import co.wedevx.digitalbank.automation.ui.pages.RegistrationPage;
//import co.wedevx.digitalbank.automation.ui.utils.ConfigReader;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//
//import java.sql.SQLException;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Map;
//
//import static co.wedevx.digitalbank.automation.ui.utils.DBUtils.runSQLSelectQuery;
//import static co.wedevx.digitalbank.automation.ui.utils.DBUtils.runSQLUpdateQuery;
//import static co.wedevx.digitalbank.automation.ui.utils.Driver.getDriver;
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//public class RegistrationSteps {
//
//    RegistrationPage registrationPage = new RegistrationPage(getDriver());
//    List<Map<String, Object>> nextValList = new ArrayList<>();
//
//    @Given("User navigates to Digital Bank signup page")
//    public void user_navigates_to_digital_bank_signup_page() {
//        getDriver().get(ConfigReader.getPropertiesValue("digitalbank.registrationpageurl"));
//        assertEquals("Digital Bank", getDriver().getTitle(), "Registration page Title mismatch");
//    }
//
//    @When("User creates account with following fields")
//    public void user_creates_account_with_following_fields(List<Map<String, String>> registrationTestDataListMap) {
//        registrationPage.fillOutRegistrationForm(registrationTestDataListMap);
//    }
//
//    @Then("User should be displayed with the message {string}")
//    public void user_should_be_displayed_with_the_message(String expectedSuccessMessage) {
//        String actualMessage = registrationPage.getSuccessMessage();
//        assertEquals(expectedSuccessMessage, actualMessage, "Success message mismatch");
//    }
//
//    @Then("the User should see the {string} required field error message {string}")
//    public void theUserShouldSeeTheRequiredFieldErrorMessage(String fieldName, String expectedErrorMessage) {
//        String actualErrorMessage = registrationPage.getRequiredFieldErrorMessage(fieldName);
//        assertEquals(expectedErrorMessage, actualErrorMessage,
//                "The error message of required " + fieldName + " field mismatch");
//    }
//
//    @Then("the following user info should be saved in the db")
//    public void theFollowingUserInfoShouldBeSavedInTheDb(List<Map<String, String>> expectedUserProfileInfoInDBList)
//            throws SQLException {
//
//        Map<String, String> expectedUserInfoMap = expectedUserProfileInfoInDBList.get(0);
//
//        String queryUserTable = String.format(
//                "SELECT * FROM users WHERE username = '%s'", expectedUserInfoMap.get("email"));
//
//        String queryUserProfile = String.format(
//                "SELECT * FROM user_profile WHERE email_address = '%s'", expectedUserInfoMap.get("email"));
//
//        List<Map<String, Object>> actualUserInfoList = runSQLSelectQuery(queryUserTable);
//        List<Map<String, Object>> actualUserProfileInfoList = runSQLSelectQuery(queryUserProfile);
//
//        assertEquals(1, actualUserInfoList.size(), "registration generated unexpected number of users");
//        assertEquals(1, actualUserProfileInfoList.size(),
//                "registration generated unexpected number of user profile");
//
//        Map<String, Object> actualUserInfoMap = actualUserInfoList.get(0);
//        Map<String, Object> actualUserProfileInfoMap = actualUserProfileInfoList.get(0);
//
//        // user_profile table validations
//        assertEquals(expectedUserInfoMap.get("title"), actualUserProfileInfoMap.get("title"));
//        assertEquals(expectedUserInfoMap.get("firstName"), actualUserProfileInfoMap.get("first_name"));
//        assertEquals(expectedUserInfoMap.get("lastName"), actualUserProfileInfoMap.get("last_name"));
//        assertEquals(expectedUserInfoMap.get("gender"), actualUserProfileInfoMap.get("gender"));
//        assertEquals(expectedUserInfoMap.get("ssn"), actualUserProfileInfoMap.get("ssn"));
//        assertEquals(expectedUserInfoMap.get("email"), actualUserProfileInfoMap.get("email_address"));
//        assertEquals(expectedUserInfoMap.get("address"), actualUserProfileInfoMap.get("address"));
//        assertEquals(expectedUserInfoMap.get("locality"), actualUserProfileInfoMap.get("locality"));
//        assertEquals(expectedUserInfoMap.get("region"), actualUserProfileInfoMap.get("region"));
//        assertEquals(expectedUserInfoMap.get("postalCode"), actualUserProfileInfoMap.get("postal_code"));
//        assertEquals(expectedUserInfoMap.get("country"), actualUserProfileInfoMap.get("country"));
//        assertEquals(expectedUserInfoMap.get("homePhone"), actualUserProfileInfoMap.get("home_phone"));
//        assertEquals(expectedUserInfoMap.get("mobilePhone"), actualUserProfileInfoMap.get("mobile_phone"));
//        assertEquals(expectedUserInfoMap.get("workPhone"), actualUserProfileInfoMap.get("work_phone"));
//
//        // users table validation
//        assertEquals(expectedUserInfoMap.get("accountNonExpired"),
//                String.valueOf(actualUserInfoMap.get("account_non_expired")));
//        assertEquals(expectedUserInfoMap.get("accountNonLocked"),
//                String.valueOf(actualUserInfoMap.get("account_non_locked")));
//        assertEquals(expectedUserInfoMap.get("credentialsNonExpired"),
//                String.valueOf(actualUserInfoMap.get("credential_non_expired")));
//        assertEquals(expectedUserInfoMap.get("enabled"),
//                String.valueOf(actualUserInfoMap.get("enabled")));
//        assertEquals(expectedUserInfoMap.get("email"),
//                String.valueOf(actualUserInfoMap.get("username")));
//
//        // Validate auto-generated ID from hibernate_sequence
//        long expectedId = Long.parseLong(String.valueOf(nextValList.get(0).get("next_val")));
//        long actualId = Long.parseLong(String.valueOf(actualUserInfoMap.get("id")));
//
//        assertEquals(expectedId, actualId, "ID mismatch");
//    }
//
//    @Given("The user with {string} is not in DB")
//    public void theUserWithIsNotInDB(String email) throws SQLException {
//
//        String deleteProfile = String.format(
//                "DELETE FROM user_profile WHERE email_address = '%s'", email);
//        String deleteUser = String.format(
//                "DELETE FROM users WHERE username = '%s'", email);
//
//        // read the current next_val BEFORE insertion
//        nextValList = runSQLSelectQuery("SELECT * FROM hibernate_sequence");
//
//        runSQLUpdateQuery(deleteProfile);
//        runSQLUpdateQuery(deleteUser);
//    }
//}




import co.wedevx.digitalbank.automation.ui.pages.RegistrationPage;
import co.wedevx.digitalbank.automation.ui.utils.ConfigReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static co.wedevx.digitalbank.automation.ui.utils.DBUtils.runSQLSelectQuery;
import static co.wedevx.digitalbank.automation.ui.utils.DBUtils.runSQLUpdateQuery;
import static co.wedevx.digitalbank.automation.ui.utils.Driver.getDriver;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RegistrationSteps {

    RegistrationPage registrationPage = new RegistrationPage(getDriver());
    List<Map<String, Object>> nextValList = new ArrayList<>();

    @Given("User navigates to Digital Bank signup page")
    public void user_navigates_to_digital_bank_signup_page() {
        getDriver().get(ConfigReader.getPropertiesValue("digitalbank.registrationpageurl"));
        assertEquals("Digital Bank", getDriver().getTitle(), "Registration page Title mismatch");
    }

    @When("User creates account with following fields")
    public void user_creates_account_with_following_fields(List<Map<String, String>> registrationTestDataListMap) {
        registrationPage.fillOutRegistrationForm(registrationTestDataListMap);
    }

    @Then("User should be displayed with the message {string}")
    public void user_should_be_displayed_with_the_message(String expectedSuccessMessage) {
        String actualMessage = registrationPage.getSuccessMessage();  // ✅ updated
        assertEquals(expectedSuccessMessage, actualMessage, "Success message mismatch");
    }

    @Then("the User should see the {string} required field error message {string}")
    public void theUserShouldSeeTheRequiredFieldErrorMessage(String fieldName, String expectedErrorMessage) {

        String actualErrorMessage = registrationPage.getRequiredFieldErrorMessage(fieldName);
        assertEquals(expectedErrorMessage, actualErrorMessage, "the error message of required" + fieldName + " field mismatch");

    }

    @Then("the following user info should be saved in the db")
    public void theFollowingUserInfoShouldBeSavedInTheDb(List<Map<String, String>> expectedUserProfileInfoInDBList) throws SQLException {
        Map<String, String> expectedUserInfoMap = expectedUserProfileInfoInDBList.get(0);
        String queryUserTable = String.format("select * from users where username = '%s'", expectedUserInfoMap.get("email"));
        String queryUserProfile = String.format("select * from user_profile where email_address = '%s'", expectedUserInfoMap.get("email"));

        List<Map<String, Object>> actualUserInfoList = runSQLSelectQuery(queryUserTable);
        List<Map<String, Object>> actualUserProfileInfoList = runSQLSelectQuery(queryUserProfile);

        assertEquals(1, actualUserInfoList.size(), "registration generated unexpected number of users");
        assertEquals(1, actualUserProfileInfoList.size(), "registration generated unexpected number of user profile");

        Map<String, Object> actualUserInfoMap = actualUserInfoList.get(0);
        Map<String, Object> actualUserProfileInfoMap = actualUserProfileInfoList.get(0);

        assertEquals(expectedUserInfoMap.get("title"), actualUserProfileInfoMap.get("title"), "registration generated wrong title");
        assertEquals(expectedUserInfoMap.get("firstName"), actualUserProfileInfoMap.get("first_name"), "registration generated wrong firstName");
        assertEquals(expectedUserInfoMap.get("lastName"), actualUserProfileInfoMap.get("last_name"), "registration generated wrong lastName");
        assertEquals(expectedUserInfoMap.get("gender"), actualUserProfileInfoMap.get("gender"), "registration generated wrong gender");
        // assertEquals(expectedUserInfoMap.get("dob"), actualUserProfileInfoMap.get("dob"), "registration generated wrong dob");
        assertEquals(expectedUserInfoMap.get("ssn"), actualUserProfileInfoMap.get("ssn"), "registration generated wrong ssn");
        assertEquals(expectedUserInfoMap.get("email"), actualUserProfileInfoMap.get("email_address"), "registration generated wrong email");
        assertEquals(expectedUserInfoMap.get("address"), actualUserProfileInfoMap.get("address"), "registration generated wrong address");
        assertEquals(expectedUserInfoMap.get("locality"), actualUserProfileInfoMap.get("locality"), "registration generated wrong locality");
        assertEquals(expectedUserInfoMap.get("region"), actualUserProfileInfoMap.get("region"), "registration generated wrong region");
        assertEquals(expectedUserInfoMap.get("postalCode"), actualUserProfileInfoMap.get("postal_code"), "registration generated wrong postalCode");
        assertEquals(expectedUserInfoMap.get("country"), actualUserProfileInfoMap.get("country"), "registration generated wrong country");
        assertEquals(expectedUserInfoMap.get("homePhone"), actualUserProfileInfoMap.get("home_phone"), "registration generated wrong homePhone");
        assertEquals(expectedUserInfoMap.get("mobilePhone"), actualUserProfileInfoMap.get("mobile_phone"), "registration generated wrong mobilePhone");
        assertEquals(expectedUserInfoMap.get("workPhone"), actualUserProfileInfoMap.get("work_phone"), "registration generated wrong workPhone");

        //validate users table
        assertEquals(expectedUserInfoMap.get("accountNonExpired"), String.valueOf(actualUserInfoMap.get("account_non_expired")), "accountNonExpired mismatch upon registration");
        assertEquals(expectedUserInfoMap.get("accountNonLocked"), String.valueOf(actualUserInfoMap.get("account_non_locked")), "accountNonLocked mismatch upon registration ");
        assertEquals(expectedUserInfoMap.get("credentialsNonExpired"), String.valueOf(actualUserInfoMap.get("credential_non_expired")), "credentialsNonExpired mismatch upon registration");
        assertEquals(expectedUserInfoMap.get("enabled"), String.valueOf(actualUserInfoMap.get("enabled")), "enabled mismatch upon registration");
        assertEquals(expectedUserInfoMap.get("email"), String.valueOf(actualUserInfoMap.get("username")), "username mismatch upon registration");
        assertEquals(nextValList.get(0).get("next_val"), actualUserInfoMap.get("id"), "ID mismatch");


        long expectedUserProfileId = Integer.parseInt(String.valueOf(nextValList.get(0).get("next_val")));
        assertEquals(expectedUserInfoMap.get("id"), "ID mismatch");

    }

    @Given("The user with {string} is not in DB")
    public void theUserWithIsNotInDB(String email) throws SQLException {
        String queryForUserProfile = String.format("DELETE from user_profile where email_address = '%s'", email);
        String queryForUsers = String.format("DELETE from users where username = '%s'", email);

        String queryToGetNextValInHibernateSeqTable = String.format("select * from hibernate_sequence");
        nextValList = runSQLSelectQuery(queryToGetNextValInHibernateSeqTable);

        runSQLUpdateQuery(queryForUserProfile);
        runSQLUpdateQuery(queryForUsers);
    }
}
