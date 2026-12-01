# Part E – Technical Code Review

**Project:** BankingSystem  
**File Reviewed:** BankingSystem.java  
**Review Type:** Technical Code Review (Second Review)  
**Reviewer:** Code Reviewer

## 1. Examination of Changes

The Code Reviewer examined the modifications submitted by the Developer in the Pull Request's Files Changed tab.

The revised code introduces several improvements, including:
- Added a method for updating the account name.
- Added a menu option for changing the account name.
- Replaced `double` with `BigDecimal` for financial calculations.
- Improved validation for deposits and withdrawals.
- Improved handling of invalid numeric inputs.
- Retained encapsulation through private account fields.

## 2. Verification of Original Issues

| No. | Original Finding | Review Result | Remarks |
|---|---|---|---|
| 1 | Inadequate withdrawal error feedback | Addressed | The program now displays the available account balance when a withdrawal cannot be completed. |
| 2 | No handling for invalid user input | Addressed | The program uses exception handling to prevent invalid numeric inputs from immediately terminating the application. |
| 3 | Hardcoded account name | Not Fully Resolved | Although a feature for changing the account name has been added, the initial account name is still hardcoded as "John." |
| 4 | Acceptance of negative deposit amounts | Resolved | The deposit method rejects zero and negative amounts. |
| 5 | Acceptance of negative withdrawal amounts | Resolved | The withdrawal method rejects zero and negative amounts. |
| 6 | Acceptance of zero-value transactions | Resolved | Both deposit and withdrawal methods reject zero-value transactions. |
| 7 | Account balance is not properly encapsulated | Resolved | Account information is stored in private fields, with controlled access through getter and setter methods. |
| 8 | Use of double for financial calculations | Resolved | The program now uses `BigDecimal` for monetary calculations. |
| 9 | Scanner is not explicitly closed | Resolved | The Scanner is explicitly closed after the menu loop. |
| 10 | Banking operations and user interface are combined | Improved | Banking operations are separated into the `BankAccount` class, although the user interface remains in the `BankingSystem` class. |

## 3. Review Comments on Problematic Lines

### Comment 1 – Hardcoded Account Name

Problematic line:

`BankAccount account = new BankAccount("John", new BigDecimal("1000"));`

**Review Comment:**

Although the Developer added an option to change the account name, the initial account name remains permanently set to "John" in the source code. Therefore, the issue is not fully resolved. Consider providing a way to specify the initial account name instead of relying on a hardcoded value.

### Comment 2 – Constructor Validation

Problematic lines:

`this.accountName = accountName;`

`this.balance = balance;`

**Review Comment:**

The constructor does not validate the initial account name or balance. Consider adding validation to prevent null or empty account names and negative initial balances.

### Comment 3 – Account Name Setter

Problematic method:

`public void setAccountName(String accountName)`

**Review Comment:**

The setter checks for null and empty values, which is helpful. However, it would be better to provide feedback when an invalid name is supplied rather than silently ignoring the update.

## 4. Identification of New Issues

The following concerns were identified during the review:

| No. | Finding | Explanation |
|---|---|---|
| 1 | Initial account name remains hardcoded | The account name still defaults to "John" instead of being configurable when the program starts. |
| 2 | Constructor lacks input validation | The constructor can accept invalid initial account information if called with inappropriate values. |
| 3 | Invalid account name update has no direct feedback from the setter | The setter silently ignores invalid values, although the current menu separately checks for empty names. |

## 5. Verification of Existing Functionality

The following test cases should be executed to verify that the existing banking features continue to work after the modifications.

| No. | Test Case | Expected Result |
|---|---|---|
| 1 | Display account | Displays the current account name and balance. |
| 2 | Valid deposit | Increases the account balance correctly. |
| 3 | Valid withdrawal | Decreases the account balance correctly. |
| 4 | Insufficient balance | Rejects the withdrawal and displays the available balance. |
| 5 | Negative deposit | Rejects the transaction. |
| 6 | Negative withdrawal | Rejects the transaction. |
| 7 | Zero deposit | Rejects the transaction. |
| 8 | Zero withdrawal | Rejects the transaction. |
| 9 | Non-numeric menu input | Displays an invalid input message without terminating the program. |
| 10 | Non-numeric transaction input | Displays an invalid amount message without terminating the program. |
| 11 | Change account name | Updates the account name successfully when a valid name is entered. |
| 12 | Empty account name | Rejects the update and retains the previous account name. |
| 13 | Exit program | Displays the thank-you message and terminates the application. |

Actual test results must be recorded by the Tester after executing the program.

## 6. Review Outcome

**Decision: Request Changes**

The revised code addresses most of the original findings and introduces improvements in transaction validation, financial calculations, exception handling, and code organization.

However, the account name issue is not yet fully resolved because the initial account name remains hardcoded as "John." The newly added option only allows the user to change the name after the account has already been initialized.

The Developer is requested to address the remaining account name concern and consider the constructor validation improvements before submitting the changes for another review.

The Pull Request should remain unapproved until the required corrections have been completed and verified.

## 7. UPDATE: As of 2:55 PM (December 1, 2026)

All issues are resolved. No further code changes are required.
