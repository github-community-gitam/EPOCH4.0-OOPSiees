package bank;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    
    // Attribute: A list to hold all Account objects (Aggregation)
    // Note: This List can hold both Account and SavingsAccount objects (Polymorphism)
    private List<Account> accounts = new ArrayList<>();
    
    // Attribute: Simple counter to generate unique account numbers
    private int nextAccountNumber = 1000; 

    // 1. Utility Method: Find an Account
    public Account findAccount(String accountNumber) {
        // Loops through the entire list to find a matching account number
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null; // Returns null if not found
    }

    // 2. Service Method: Create and Add an Account
    public void createAccount(String holderName, double initialBalance, String type) {
        String newNumber = String.valueOf(nextAccountNumber++);
        Account newAccount = null;

        if (type.equalsIgnoreCase("savings")) {
            // Creates a SavingsAccount object
            newAccount = new SavingsAccount(newNumber, holderName, initialBalance, 0.02); // 2% rate
        } else {
            // Default to the base Account object
            newAccount = new Account(newNumber, holderName, initialBalance);
        }

        accounts.add(newAccount); // Add the object to the list
        System.out.println("✅ Account created successfully! Number: " + newNumber + " (" + type + ")");
    }
    
    // 3. Service Method: Deposit funds
    public void deposit(String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        if (account != null) {
            account.deposit(amount); 
        } else {
            System.out.println("Error: Account not found.");
        }
    }

    // 4. Service Method: Withdraw funds
    public void withdraw(String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        if (account != null) {
            // Polymorphism in action: Java calls the correct withdraw() method
            // (either Account's basic or SavingsAccount's overridden version)
            account.withdraw(amount);
        } else {
            System.out.println("Error: Account not found.");
        }
    }
    
    // 5. Service Method: Display a single account balance
    public void checkBalance(String accountNumber) {
        Account account = findAccount(accountNumber);
        if (account != null) {
            System.out.println("Account Number " + accountNumber + " Balance: $" + account.getBalance());
        } else {
            System.out.println("Error: Account not found.");
        }
    }
}