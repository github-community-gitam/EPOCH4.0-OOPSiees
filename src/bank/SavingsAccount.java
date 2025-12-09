package bank;

// SavingsAccount extends Account (Inheritance)
public class SavingsAccount extends Account {
    
    // New attribute specific to SavingsAccount
    private double interestRate; 

    // Constructor: Must call the parent constructor first using 'super'
    public SavingsAccount(String number, String name, double initialBalance, double rate) {
        // Calls the Account class constructor to set number, name, and balance
        super(number, name, initialBalance);
        this.interestRate = rate;
    }

    // New method specific to SavingsAccount
    public void applyInterest() {
        // 1. Calculate interest based on the current balance and rate
        // 2. Use the inherited deposit() method to add the interest to the balance
        double interest = getBalance() * interestRate;
        deposit(interest); 
        System.out.println("Interest applied. Rate: " + interestRate);
    }
    
    // Polymorphism: Overriding the parent's withdraw method
    @Override
    public boolean withdraw(double amount) {
        // Enforce a minimum balance rule (e.g., must maintain at least $100)
        double requiredMinimum = 100.00;
        
        if (getBalance() - amount < requiredMinimum) {
            System.out.println("Withdrawal denied. Savings accounts require a minimum balance of $" + requiredMinimum);
            return false;
        }
        
        // If the rule passes, call the parent Account's withdraw method to process the transaction
        return super.withdraw(amount);
    }
}