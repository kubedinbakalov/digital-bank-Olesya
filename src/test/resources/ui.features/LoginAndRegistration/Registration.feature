@Registration
Feature: Digital Bank Registration Page

  Background:
    Given The user with "me@test.com" is not in DB
    And User navigates to Digital Bank signup page

  @Test
  Scenario: Positive Case. As a user, I want to successfully create a Digital Bank account
    When User creates account with following fields
      | title | firstName | lastName | gender | dob        | ssn         | email      | password  | address    | locality | region | postalCode | country | homePhone  | mobilePhone | workPhone  | termsCheckMark |
      | Mr.   | Jack      | Test     | M      | 12/12/1995 | 123-56-7890 | me@test.com | Tester123 | 12 Main St | City     | WA     | 98642      | USA     | 3608914423 | 3602319999  | 3608923345 | true           |

    Then User should be displayed with the message "Success Registration Successful. Please Login."
    Then the following user info should be saved in the db
      | title | firstName | lastName | gender | dob        | ssn         | email      | password  | address    | locality | region | postalCode | country | homePhone  | mobilePhone | workPhone   |accountNonExpire | accountNonLocked | credentialsNonExpired | enabled |
      | Mr.   | Jack      | Test     | M      | 12/12/1995 | 123-56-7890 | me@test.com | Tester123 | 12 Main St | City     | WA     | 98642      | USA     | 3608914423 | 3602319999  | 3608923345 |true             | true             |true                   |true     |


  @NegativeRegistrationCases
  Scenario Outline: Negative Test Cases. Users should not register without valid data
    When User creates account with following fields
      | title   | firstName   | lastName   | gender   | dob   | ssn   | email   | password   | address   | locality | region | postalCode | country | homePhone | mobilePhone | workPhone | termsCheckMark |
      | <title> | <firstName> | <lastName> | <gender> | <dob> | <ssn> | <email> | <password> | <address> | <locality> | <region> | <postalCode> | <country> | <homePhone> | <mobilePhone> | <workPhone> | <termsCheckMark> |

    Then the User should see the "<fieldWithError>" required field error message "<errorMessage>"

    Examples:
      | title | firstName | lastName | gender | dob | ssn | email | password | address | locality | region | postalCode | country | homePhone | mobilePhone | workPhone | termsCheckMark | fieldWithError | errorMessage                            |
      |       |           |          |        |     |     |       |          |         |          |        |            |         |           |             |           |                | title          | Please select an item in the list.     |
      | Mr.   |           |          |        |     |     |       |          |         |          |        |            |         |           |             |           |                | firstName      | Please fill out this field.            |
      | Mr.   | Jack      |          | M      |     |     |       |          |         |          |        |            |         |           |             |           |                | lastName       | Please fill out this field.            |




#@Registration
#Feature: Digital Bank Registration Page
#
#  Background:
#    Given The user with "me@test.com" is not in DB
#    And User navigates to Digital Bank signup page
#
#@Test
#  Scenario: Positive Case. As a user, I want to successfully create Digital Bank account
#    When User creates account with following fields
#      | title | firstName | lastName | gender | dob        |ssn         |email      |password  | address   | locality | region | postalCode | country | homePhone  | mobilePhone | workPhone  |termsCheckMark  |
#      | Mr.   | Jack      | Test     | M      | 12/12/1995 |123-56-7890 |me@test.com|Tester123 |12 Main St | City     | Wa     | 98642      | USA     | 3608914423 | 3602319999  | 3608923345 |true            |
#    Then User should be displayed with the message "Success Registration Successful. Please Login."
#    Then the following user info should be saved in the db
#      | title | firstName | lastName | gender | dob        |ssn         |email      |password  | address   | locality | region | postalCode | country | homePhone  | mobilePhone | workPhone  |
#      | Mr.   | Jack      | Test     | M      | 12/12/1995 |123-56-7890 |me@test.com|Tester123 |12 Main St | City     | Wa     | 98642      | USA     | 3608914423 | 3602319999  | 3608923345 |
#
#  @NegativeRegistrationCases
#    Scenario Outline:  Negative Test Cases.  As a Digital Bank Admin I want to make sure users can not register without providing all valid data
#    When User creates account with following fields
#      | title     | firstName   | lastName    | gender   | dob   |ssn    |email   | password   | address   | locality   | region   | postalCode   | country  | homePhone   | mobilePhone  | workPhone   | termsCheckMark  |
#      | <title>   | <firstName> | <lastName>  | <gender> | <dob> |<ssn>  |<email> | <password> | <address> | <locality> | <region> | <postalCode> | <country>| <homePhone> | <mobilePhone>| <workPhone> |<termsCheckMark> |
#    Then the User should see the "<fieldWithError>" required field error message "<errorMessage>"
#
#
#    Examples:
#      | title | firstName | lastName | gender | dob      |ssn        |email      | password  | address   | locality | region | postalCode | country | homePhone  | mobilePhone | workPhone  | termsCheckMark |fieldWithError | errorMessage |
#      |       |           |          |        |          |           |           |           |           |          |        |            |         |            |             |            |                | title         | Please select an item in the list. |
#      | Mr.   |           |          |        |          |           |           |           |           |          |        |            |         |            |             |            |                | firstName     | Please fill out this field.        |
#      | Mr.   | Jack      |   Test   |   M    |          |           |           |           |           |          |        |            |         |            |             |            |                |Last Name      | Please fill out this field.        |
