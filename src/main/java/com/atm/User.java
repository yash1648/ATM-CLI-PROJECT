package com.atm;

public class User {
    private String userId;
    private String userPin;
    private String accountNumber;

    public User(String userId, String userPin, String accountNumber) {
        this.userId = userId;
        this.userPin = userPin;
        this.accountNumber = accountNumber;
    }

    public String getUserId() {
        return userId;
    }

    public String getUserPin() {
        return userPin;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public boolean authenticate(String inputId, String inputPin) {
        return this.userId.equals(inputId) && this.userPin.equals(inputPin);
    }
}
