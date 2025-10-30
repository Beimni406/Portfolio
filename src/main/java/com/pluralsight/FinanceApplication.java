package com.pluralsight;

import com.pluralsight.finance.BankAccount;
import com.pluralsight.finance.Valuable;

public class FinanceApplication {
    public static void main(String[] args) {
        // Student: Beimnet Kifle
        // Project: Portfolio - Part 2 (Finance Application)
        // Date: 10/30/2025

        BankAccount account1 = new BankAccount("Pam", "123", 12500);
        Valuable account2 = new BankAccount("Gary", "456", 1500);

        // Deposit to first account
        account1.deposit(100);

        // account2.deposit(100); //  This will cause an error if uncommented because Valuable has no deposit() method

        System.out.println("Account 1 Value: " + account1.getValue());
        System.out.println("Account 2 Value: " + account2.getValue());
    }
}
