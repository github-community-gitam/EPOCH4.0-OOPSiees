package bank;

public class Account {
    
    // Attributes (Data)
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    // Constructor
    public Account(String number, String name, double initialBalance) {
        this.accountNumber = number;
        this.accountHolderName = name;
        this.balance = initialBalance;
    }

    // Behaviors (Methods)

    public void deposit(double amount) {
        // Logic: Check if amount > 0, then increase balance.
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Deposited $" + amount + ". New balance: $" + this.balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public boolean withdraw(double amount) {
        // Logic: Check if amount > 0 AND if balance is sufficient, then decrease balance.
        if (amount > 0 && this.balance >= amount) {
            this.balance -= amount;
            System.out.println("Withdrew $" + amount + ". Remaining balance: $" + this.balance);
            return true;
        } else if (amount > 0) {
            System.out.println("Withdrawal failed. Insufficient funds.");
            return false;
        } else {
            System.out.println("Withdrawal amount must be positive.");
            return false;
        }
    }

    // Getters
    public String getAccountNumber() {
        return this.accountNumber;
    }

    public double getBalance() {
        return this.balance;
    }
    
    public String getAccountHolderName() {
        return this.accountHolderName;
    }
    
    // Optional: Standard method for printing account details easily
    @Override
    public String toString() {
        return "Account [Number=" + accountNumber + ", Holder=" + accountHolderName + ", Balance=$" + balance + "]";
    }
}