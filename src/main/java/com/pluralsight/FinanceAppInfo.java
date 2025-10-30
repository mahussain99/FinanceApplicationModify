package com.pluralsight;

import com.pluralsight.finance.BankAccount;
import com.pluralsight.finance.Valuable;

public class FinanceAppInfo {
    public static void main(String[] args) {

        BankAccount account1 = new BankAccount("Mohammad", "99999", 10100);
        Valuable account2 = new BankAccount("Hussain", "101010", 15000);
// try to deposit money into both accounts
        account1.deposit(100);
        //account2.deposit(100);
    }
}
