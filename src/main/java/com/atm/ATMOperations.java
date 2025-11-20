package com.atm;

import java.util.Scanner;

public class ATMOperations {
    private Account account;
    private Scanner scanner;

    public ATMOperations(Account account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    public void showTransactionHistory() {
        System.out.println("\n========== Transaction History ==========");
        if (account.getTransactionHistory().isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (Transaction transaction : account.getTransactionHistory()) {
                System.out.println(transaction);
            }
        }
        System.out.println("=========================================\n");
    }

    public void performWithdraw() {
        System.out.print("\nEnter amount to withdraw: ₹");
        double amount = scanner.nextDouble();
        
        if (account.withdraw(amount)) {
            System.out.println("✓ Withdrawal successful!");
            System.out.println("Current Balance: ₹" + account.getBalance());
        }
    }

    public void performDeposit() {
        System.out.print("\nEnter amount to deposit: ₹");
        double amount = scanner.nextDouble();
        
        account.deposit(amount);
        System.out.println("✓ Deposit successful!");
        System.out.println("Current Balance: ₹" + account.getBalance());
    }

    public void performTransfer(Account recipientAccount) {
        System.out.print("\nEnter recipient account number: ");
        String recipientAccNum = scanner.next();
        
        if (!recipientAccNum.equals(recipientAccount.getAccountNumber())) {
            System.out.println("✗ Invalid recipient account number!");
            return;
        }
        
        System.out.print("Enter amount to transfer: ₹");
        double amount = scanner.nextDouble();
        
        if (account.transfer(recipientAccount, amount)) {
            System.out.println("✓ Transfer successful!");
            System.out.println("Current Balance: ₹" + account.getBalance());
        }
    }

    public void checkBalance() {
        System.out.println("\nCurrent Balance: ₹" + account.getBalance());
    }
}
