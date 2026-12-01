# Code Review Findings – BankingSystem.java

**Project:** BankingSystem  
**File Reviewed:** BankingSystem.java  
**Review Type:** Initial Code Review  
**Reviewer:** Code Reviewer

## Identified Issues

| No. | Category | Identified Issue | Description |
|---|---|---|---|
| 1 | Logical Errors / User Feedback | Inadequate withdrawal error feedback | Although the program displays "Insufficient balance." when the withdrawal amount exceeds the available balance, it does not provide additional information, such as the available balance or the maximum amount that can be withdrawn. |
| 2 | Exception Handling / Input Validation | No handling for invalid user input | The program does not handle non-numeric inputs. Entering letters or other unexpected characters when a number is expected can cause an `InputMismatchException`, terminating the program. |
| 3 | Account Management / Functionality | Fixed account name and no authentication | The account name is permanently set to "John." Users cannot customize their account name, create another account, or log in using account credentials such as a username and password. |
| 4 | Input Validation / Logical Errors | Acceptance of negative deposit amounts | The `deposit()` method accepts negative values without validation. This allows users to decrease their account balance through a deposit transaction and can result in an invalid negative balance. The program also incorrectly displays "Deposit successful!" for this transaction. |
| 5 | Input Validation / Logical Errors | Acceptance of negative withdrawal amounts | The `withdraw()` method does not check whether the withdrawal amount is positive. Entering a negative amount can increase the account balance instead of decreasing it. |
| 6 | Input Validation | Acceptance of zero-value transactions | The program allows users to deposit or withdraw zero without rejecting the transaction. These operations should be validated to prevent unnecessary or meaningless transactions. |
| 7 | Encapsulation / Security | Account balance is not properly encapsulated | The `balance` variable is declared as `static` without a `private` access modifier. Other classes in the same package can directly access and modify the balance without using the designated banking methods. |
| 8 | Data Accuracy / Reliability | Use of `double` for financial calculations | The program uses the `double` data type for monetary values. Floating-point arithmetic can introduce precision errors when performing financial calculations. Using `BigDecimal` would be more appropriate for handling monetary values. |
| 9 | Resource Management | Scanner is not explicitly closed | The `Scanner` object created in the `main()` method is not explicitly closed. Proper resource management should be considered, while ensuring that closing the scanner does not prematurely close `System.in` when it is still needed. |
| 10 | Maintainability / Code Organization | Banking operations and user interface are combined | The program handles menu display, user input, transaction processing, and transaction messages within a single class. Separating banking operations from the user interface would improve code organization, maintainability, and reusability. |
