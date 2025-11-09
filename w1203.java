/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeek12;

/**
 *
 * @author HP
 */
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

   class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("❌ Insufficient funds! Available balance: " + balance);
        } else {
            balance -= amount;
            System.out.println("✅ Withdrawal successful! Remaining balance: " + balance);
        }
    }
public class w1203 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000.0);

        try {
            account.withdraw(500.0);  // OK
            account.withdraw(700.0);  // Will throw exception
        } catch (InsufficientFundsException e) {
            System.out.println("⚠️ Transaction failed: " + e.getMessage());
        }

        System.out.println("Thank you for using our banking system!");
    }
}
