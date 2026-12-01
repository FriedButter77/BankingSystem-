import java.math.BigDecimal;
import java.util.Scanner;

class BankAccount {
    private String accountName;
    private BigDecimal balance;

    public BankAccount(String accountName, BigDecimal balance) {
        if (accountName == null || accountName.trim().isEmpty()) {
            throw new IllegalArgumentException("Account name cannot be empty.");
        }

        if (balance == null || balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }

        this.accountName = accountName.trim();
        this.balance = balance;
    }

    public String getAccountName() {
        return accountName;
    }

    public boolean setAccountName(String accountName) {
        if (accountName == null || accountName.trim().isEmpty()) {
            return false;
        }

        this.accountName = accountName.trim();
        return true;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public boolean deposit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        balance = balance.add(amount);
        return true;
    }

    public boolean withdraw(BigDecimal amount) {
        if (amount == null ||
            amount.compareTo(BigDecimal.ZERO) <= 0 ||
            amount.compareTo(balance) > 0) {
            return false;
        }

        balance = balance.subtract(amount);
        return true;
    }
}

public class BankingSystem {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            BankAccount account = new BankAccount(
                "John",
                new BigDecimal("1000")
            );

            int choice = 0;

            do {
                System.out.println("\n===== BANKING SYSTEM =====");
                System.out.println("1. Display Account");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Change Account Name");
                System.out.println("5. Exit");

                System.out.print("Enter choice: ");

                try {
                    choice = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a valid menu number.");
                    continue;
                }

                if (choice == 1) {

                    System.out.println("Account Name: " + account.getAccountName());
                    System.out.println("Balance: " + account.getBalance().toPlainString());

                } else if (choice == 2) {

                    System.out.print("Enter deposit amount: ");

                    try {
                        BigDecimal amount = new BigDecimal(sc.nextLine().trim());

                        if (account.deposit(amount)) {
                            System.out.println("Deposit successful!");
                            System.out.println("New Balance: "
                                + account.getBalance().toPlainString());
                        } else {
                            System.out.println("Invalid amount. Deposit must be greater than 0.");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount. Please enter a valid number.");
                    }

                } else if (choice == 3) {

                    System.out.print("Enter withdrawal amount: ");

                    try {
                        BigDecimal amount = new BigDecimal(sc.nextLine().trim());

                        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                            System.out.println("Invalid amount. Withdrawal must be greater than 0.");

                        } else if (account.withdraw(amount)) {
                            System.out.println("Withdrawal successful!");
                            System.out.println("New Balance: "
                                + account.getBalance().toPlainString());

                        } else {
                            System.out.println("Insufficient balance. Available balance: "
                                + account.getBalance().toPlainString());
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount. Please enter a valid number.");
                    }

                } else if (choice == 4) {

                    System.out.print("Enter new account name: ");
                    String newName = sc.nextLine();

                    if (account.setAccountName(newName)) {
                        System.out.println("Account name successfully updated!");
                        System.out.println("New Account Name: " + account.getAccountName());
                    } else {
                        System.out.println("Invalid name. Account name cannot be empty.");
                    }

                } else if (choice == 5) {

                    System.out.println("Thank you for banking!");

                } else {

                    System.out.println("Invalid choice.");

                }

            } while (choice != 5);
        }
    }
}
