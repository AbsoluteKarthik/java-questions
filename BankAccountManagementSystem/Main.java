class BankAccount {
    private int accountNumber;
    private String accountHolderName;
    private double balance;

    // Parameterized constructor
    public BankAccount(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // Deposit money into the account
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Please enter a valid deposit amount.");
        }
    }

    // Withdraw money from the account
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Please enter a valid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }

    // Display the current balance
    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    // Display account details
    public void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: " + balance);
    }
}

public class Main {
    public static void main(String[] args) {
        // Create two independent bank accounts
        BankAccount account1 = new BankAccount(1001, "Karthik", 5000.0);
        BankAccount account2 = new BankAccount(1002, "Rahul", 3000.0);

        System.out.println("----- Account 1 -----");
        account1.deposit(2000.0);
        account1.withdraw(1500.0);
        account1.checkBalance();
        account1.displayDetails();

        System.out.println("\n----- Account 2 -----");
        account2.deposit(1000.0);
        account2.withdraw(5000.0);
        account2.checkBalance();
        account2.displayDetails();
    }
}
