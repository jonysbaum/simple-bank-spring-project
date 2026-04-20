package com.jonysbaum.simple_banking_site;

import com.jonysbaum.simple_banking_site.Exceptions.AmountException;
import lombok.Getter;
import lombok.Setter;

import java.sql.SQLException;

@Setter
@Getter
public class Account {
    private int id;

    private String type;

    private double balance;

    public Account(int id, String type, double balance) {
        this.id = id;
        this.type = type;
        this.balance = balance;
    }

    public void deposit(double amount) throws AmountException, SQLException {
        if (amount < 1) {
            throw new AmountException("The minimum deposit is $1.00");
        } else  {
            double newBalance = balance + amount;
            setBalance(newBalance);
            DataSource.updateAccountBalance( id, newBalance);
        }
    }

    public void withdraw(double amount) throws AmountException, SQLException {
        if (amount < 0) {
            throw new AmountException("Withdraw amount must be $1.00 or greater");
        } else if (amount > getBalance()) {
            throw new AmountException("Insufficient funds");
        } else {
            double newBalance = balance - amount;
            setBalance(newBalance);
            DataSource.updateAccountBalance(id, newBalance);
        }
    }
}
