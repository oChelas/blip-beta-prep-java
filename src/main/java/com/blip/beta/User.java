package com.blip.beta;

public class User {
    private String username;
    private double balance;

    public User(String username, double initialBalance) {
        this.username = username;
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void deductBalance(double amount) {
        this.balance -= amount;
    }
}