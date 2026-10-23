import java.util.ArrayList;
import java.util.Scanner;

// Custom exception classes
class InvalidWithdrawalAmountException extends Exception {
    public InvalidWithdrawalAmountException(String message) {
        super(message);
    }
}

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class WithdrawalLimitExceededException extends Exception {
    public WithdrawalLimitExceededException(String message) {
        super(message);
    }
}

class InvalidDepositAmountException extends Exception {
    public InvalidDepositAmountException(String message) {
        super(message);
    }
}

// BankAccount class
class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private double maximumWithdrawalLimit;

    private ArrayList<String> transactionHistory = new ArrayList<>();

    public BankAccount(String accountNumber, String accountHolderName,
                       double balance, double maximumWithdrawalLimit) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.maximumWithdrawalLimit = maximumWithdrawalLimit;
    }

    public double getBalance() {
        return balance;
    }

    public void withdraw(double amount)
            throws InvalidWithdrawalAmountException,
                   InsufficientBalanceException,
                   WithdrawalLimitExceededException {

        // Validate before changing the balance
        if (amount <= 0) {
            throw new InvalidWithdrawalAmountException(
                    "Withdrawal amount must be greater than zero.");
        }

        if (amount > balance) {
            throw new InsufficientBalanceException(
                    "Insufficient account balance.");
        }

        if (amount > maximumWithdrawalLimit) {
            throw new WithdrawalLimitExceededException(
                    "Withdrawal exceeds the permitted transaction limit.");
        }

        balance -= amount;

        String record = "Withdrawal: Rs. " + amount
                + " | Balance: Rs. " + balance;
        transactionHistory.add(record);

        System.out.println("Transaction successful!");
        System.out.println("Withdrawn: Rs. " + amount);
        System.out.println("Remaining balance: Rs. " + balance);
    }

    public void deposit(double amount)
            throws InvalidDepositAmountException {

        if (amount <= 0) {
            throw new InvalidDepositAmountException(
                    "Deposit amount must be greater than zero.");
        }

        balance += amount;

        String record = "Deposit: Rs. " + amount
                + " | Balance: Rs. " + balance;
        transactionHistory.add(record);

        System.out.println("Deposit successful!");
        System.out.println("Deposited: Rs. " + amount);
        System.out.println("Updated balance: Rs. " + balance);
    }

    public void displayDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account number: " + accountNumber);
        System.out.println("Account holder: " + accountHolderName);
        System.out.println("Current balance: Rs. " + balance);
        System.out.println("Maximum withdrawal limit: Rs. "
                + maximumWithdrawalLimit);
    }

    public void displayHistory() {
        System.out.println("\n--- Transaction History ---");

        if (transactionHistory.isEmpty()) {
            System.out.println("No successful transactions yet.");
            return;
        }

        for (String transaction : transactionHistory) {
            System.out.println(transaction);
        }
    }
}

// Main class
public class BankTransactionApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Bank Transaction Validation System ===");

        System.out.print("Enter account number: ");
        String accountNumber = sc.nextLine();

        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();

        System.out.print("Enter initial balance: ");
        double initialBalance = sc.nextDouble();

        System.out.print("Enter maximum withdrawal limit: ");
        double limit = sc.nextDouble();

        if (initialBalance < 0 || limit <= 0) {
            System.out.println(
                    "Initial balance must be non-negative and limit must be positive.");
            sc.close();
            return;
        }

        BankAccount account = new BankAccount(
                accountNumber, name, initialBalance, limit);

        int successful = 0;
        int unsuccessful = 0;
        int choice;

        do {
            System.out.println("\n1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. View account details");
            System.out.println("4. View transaction history");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter withdrawal amount: Rs. ");
                double amount = sc.nextDouble();

                try {
                    account.withdraw(amount);
                    successful++;
                } catch (InvalidWithdrawalAmountException
                         | InsufficientBalanceException
                         | WithdrawalLimitExceededException e) {
                    System.out.println("Transaction failed: " + e.getMessage());
                    unsuccessful++;
                }

            } else if (choice == 2) {
                System.out.print("Enter deposit amount: Rs. ");
                double amount = sc.nextDouble();

                try {
                    account.deposit(amount);
                    successful++;
                } catch (InvalidDepositAmountException e) {
                    System.out.println("Transaction failed: " + e.getMessage());
                    unsuccessful++;
                }

            } else if (choice == 3) {
                account.displayDetails();

            } else if (choice == 4) {
                account.displayHistory();

            } else if (choice == 5) {
                System.out.println("Exiting application...");

            } else {
                System.out.println("Invalid menu choice.");
            }

        } while (choice != 5);

        System.out.println("\n=== Final Transaction Report ===");
        System.out.println("Final balance: Rs. " + account.getBalance());
        System.out.println("Successful transactions: " + successful);
        System.out.println("Unsuccessful transactions: " + unsuccessful);
        account.displayHistory();

        sc.close();
    }
}