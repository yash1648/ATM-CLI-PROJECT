package com.atm;

import java.util.ArrayList;
import java.util.List;

public class Account {
    private String accountNumber;
    private double balance;
    private List<Transaction> transactionHistory;

    public Account(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return false;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return false;
        }
        balance -= amount;
        transactionHistory.add(new Transaction("WITHDRAW", amount, balance));
        return true;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }
        balance += amount;
        transactionHistory.add(new Transaction("DEPOSIT", amount, balance));
    }

    public boolean transfer(Account recipient, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return false;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return false;
        }
        balance -= amount;
        recipient.balance += amount;
        transactionHistory.add(new Transaction("TRANSFER-OUT", amount, balance));
        recipient.transactionHistory.add(new Transaction("TRANSFER-IN", amount, recipient.balance));
        return true;
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }
}
