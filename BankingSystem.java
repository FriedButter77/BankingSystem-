import java.util.Scanner;

class BankAccount {
    private String accountName;
    private double balance;

    public BankAccount(String accountName, double balance) {
        this.accountName = accountName;
        this.balance = balance;
    }

    public String getAccountName() {
        return accountName;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double a) {
        if (a <= 0) {
            return false;
        }
        balance = balance + a;
        return true;
    }

    public boolean withdraw(double a) {
        if (a <= 0 || a > balance) {
            return false;
        }
        balance = balance - a;
        return true;
    }
}

public class BankingSystem {

    public static void main(String[] args) {
        BankAccount account = new BankAccount("John", 1000);
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Display Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                sc.next();
                continue;
            }

            choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("Account Name: " + account.getAccountName());
                System.out.println("Balance: " + account.getBalance());
            } else if (choice == 2) {
                System.out.print("Enter amount: ");
                if (!sc.hasNextDouble()) {
                    System.out.println("Invalid amount. Please enter a number.");
                    sc.next();
                    continue;
                }
                double amount = sc.nextDouble();
                if (account.deposit(amount)) {
                    System.out.println("Deposit successful!");
                    System.out.println("New Balance: " + account.getBalance());
                } else {
                    System.out.println("Invalid amount. Deposit must be greater than 0.");
                }
            } else if (choice == 3) {
                System.out.print("Enter amount: ");
                if (!sc.hasNextDouble()) {
                    System.out.println("Invalid amount. Please enter a number.");
                    sc.next();
                    continue;
                }
                double amount = sc.nextDouble();
                if (amount <= 0) {
                    System.out.println("Invalid amount. Withdrawal must be greater than 0.");
                } else if (account.withdraw(amount)) {
                    System.out.println("Withdrawal successful!");
                    System.out.println("New Balance: " + account.getBalance());
                } else {
                    System.out.println("Insufficient balance. Available balance: " + account.getBalance());
                }
            } else if (choice == 4) {
                System.out.println("Thank you for banking!");
            } else {
                System.out.println("Invalid choice.");
            }

        } while (choice != 4);
        sc.close();
    }
}