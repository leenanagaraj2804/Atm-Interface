import java.util.ArrayList;
import java.util.Scanner;

class BankAccount {
    private double balance;
    private ArrayList<String> transactionHistory;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
        transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with balance: " + initialBalance);
    }

    public void deposit(double amount) {
        balance += amount;
        transactionHistory.add("Deposited: " + amount);
        System.out.println("Amount deposited successfully.");
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrawn: " + amount);
            System.out.println("Please collect your cash.");
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void transfer(double amount) {
        if (amount <= balance) {
            balance -= amount;
            transactionHistory.add("Transferred: " + amount);
            System.out.println("Transfer successful.");
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void showBalance() {
        System.out.println("Current Balance: " + balance);
    }

    public void showTransactionHistory() {
        System.out.println("\nTransaction History:");
        for (String transaction : transactionHistory) {
            System.out.println(transaction);
        }
    }
}

public class AtmInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int userPIN = 1234;

        System.out.print("Enter your PIN: ");
        int enteredPIN = sc.nextInt();

        if (enteredPIN != userPIN) {
            System.out.println("Incorrect PIN. Access denied!");
            return;
        }

        BankAccount account = new BankAccount(5000);
        int choice;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    account.showTransactionHistory();
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    account.withdraw(sc.nextDouble());
                    break;

                case 3:
                    System.out.print("Enter amount to deposit: ");
                    account.deposit(sc.nextDouble());
                    break;

                case 4:
                    System.out.print("Enter amount to transfer: ");
                    account.transfer(sc.nextDouble());
                    break;

                case 5:
                    account.showBalance();
                    break;

                case 6:
                    System.out.println("Thank you for using ATM!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);

        sc.close();
    }
}