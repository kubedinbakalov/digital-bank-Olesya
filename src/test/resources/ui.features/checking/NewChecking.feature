Feature: Creating a new checking account

  Scenario:  Create a standard individual checking account
    Given the user logged in as "POARTS2023@GMAIL.COM" "02Feb2002!!"
    When the user creates a new checking account with the following data
      | checkingAccountType | accountOwnership | accountName                  | initialDepositAmount |
      | Standard Checking   | Individual       | Nadya Smith Second Checking  | 1000000.0            |
    Then the user should see the green "Confirmation Successfully created new Standard Checking account named Nadya Smith Second Checking" message
    And the user should see newly added account card
      | accountName                 | accountType       | ownership   | accountNumber | interestRate  | balance    |
      | Nadya Smith Second Checking | Standard Checking | Individual  | 486142599     | 0.0%          | 1000000.00 |
    And the user should see the following transactions
      | date             | category | description                | amount       | balance   |
      | 2025-07-16 00:42 | Income   | 845339969 (DPT) - Deposit  | 1000000.00   | 1000000.00|