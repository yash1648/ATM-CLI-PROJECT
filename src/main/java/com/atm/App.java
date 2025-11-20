package com.atm;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
/**
 * Hello world!
 *
 */
public class App 
{
     private static Map<String, User> users = new HashMap<>();
    private static Map<String, Account> accounts = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeData();
        
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║     WELCOME TO ATM INTERFACE       ║");
        System.out.println("╚════════════════════════════════════╝");
        
        User currentUser = authenticateUser();
        if (currentUser != null) {
            Account currentAccount = accounts.get(currentUser.getAccountNumber());
            ATMOperations operations = new ATMOperations(currentAccount);
            showMainMenu(operations, currentAccount);
        } else {
            System.out.println("✗ Authentication failed. Exiting...");
        }
    }

    private static void initializeData() {
        User user1 = new User("user123", "1234", "ACC001");
        User user2 = new User("user456", "5678", "ACC002");
        
        users.put("user123", user1);
        users.put("user456", user2);
        
        accounts.put("ACC001", new Account("ACC001", 10000.0));
        accounts.put("ACC002", new Account("ACC002", 15000.0));
    }

    private static User authenticateUser() {
        System.out.print("\nEnter User ID: ");
        String userId = scanner.next();
        
        System.out.print("Enter PIN: ");
        String pin = scanner.next();
        
        User user = users.get(userId);
        if (user != null && user.authenticate(userId, pin)) {
            System.out.println("✓ Authentication successful!\n");
            return user;
        }
        return null;
    }

    private static void showMainMenu(ATMOperations operations, Account currentAccount) {
        boolean running = true;
        
        while (running) {
            System.out.println("\n┌─────────────── MAIN MENU ───────────────┐");
            System.out.println("│ 1. Transaction History                  │");
            System.out.println("│ 2. Withdraw                             │");
            System.out.println("│ 3. Deposit                              │");
            System.out.println("│ 4. Transfer                             │");
            System.out.println("│ 5. Check Balance                        │");
            System.out.println("│ 6. Quit                                 │");
            System.out.println("└─────────────────────────────────────────┘");
            System.out.print("Select option: ");
            
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    operations.showTransactionHistory();
                    break;
                case 2:
                    operations.performWithdraw();
                    break;
                case 3:
                    operations.performDeposit();
                    break;
                case 4:
                    Account recipientAccount = accounts.get("ACC002");
                    operations.performTransfer(recipientAccount);
                    break;
                case 5:
                    operations.checkBalance();
                    break;
                case 6:
                    System.out.println("\nThank you for using ATM. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("✗ Invalid option! Please try again.");
            }
        }
        scanner.close();
    }
}