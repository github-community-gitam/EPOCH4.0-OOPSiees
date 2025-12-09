package bank;

import java.util.Scanner;

public class MainApp {
    
    // Attributes for the application
    private static Bank bank = new Bank();
    private static Scanner scanner = new Scanner(System.in);

    // The main method is the entry point of the Java program
    public static void main(String[] args) {
        System.out.println("--- OOPSiess!! Club Bank System Initiated ---");
        runApplication();
    }

    // Method containing the main application loop
    private static void runApplication() {
        boolean running = true;
        while (running) {
            displayMenu();
            
            // Handle menu choice
            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume the newline left by nextInt()
                
                switch (choice) {
                    case 1: createAccount(); break;
                    case 2: depositFunds(); break;
                    case 3: withdrawFunds(); break;
                    case 4: checkBalance(); break;
                    case 5: running = false; break;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 5.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear the invalid input
            }
            System.out.println("--------------------------------------------");
        }
        System.out.println("Thank you for using the Bank System. Goodbye!");
        // Important: Close the scanner when done!
        scanner.close(); 
    }

    // Method to display the options
    private static void displayMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Create New Account");
        System.out.println("2. Deposit Funds");
        System.out.println("3. Withdraw Funds");
        System.out.println("4. Check Balance");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }
    
    // --- Interaction Methods (Calling the Bank Manager) ---
    
    private static void createAccount() {
        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Initial Deposit Amount: $");
        double initialDeposit = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        System.out.print("Enter Account Type (Savings or Other): ");
        String type = scanner.nextLine();
        
        bank.createAccount(name, initialDeposit, type);
    }
    
    private static void depositFunds() {
        System.out.print("Enter Account Number: ");
        String number = scanner.nextLine();
        System.out.print("Enter Deposit Amount: $");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        bank.deposit(number, amount);
    }

    private static void withdrawFunds() {
        System.out.print("Enter Account Number: ");
        String number = scanner.nextLine();
        System.out.print("Enter Withdrawal Amount: $");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // Consume newline

        bank.withdraw(number, amount);
    }
    
    private static void checkBalance() {
        System.out.print("Enter Account Number: ");
        String number = scanner.nextLine();
        
        bank.checkBalance(number);
    }
}