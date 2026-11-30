package org.example;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class BankAccountManagerTest {


    @Test
    void depositShouldIncreaseBalance() {
        BankAccountManager manager = new BankAccountManager();
        BankAccount account = new BankAccount(101, "Junaid", new BigDecimal("1000"));
        manager.addAccount(account);
        manager.deposit(101, new BigDecimal("200"));
        assertEquals(new BigDecimal("1200"), account.getBalance());
    }


    @Test
    void withdrawShouldRejectInsufficientFunds() {
        BankAccountManager manager = new BankAccountManager();
        BankAccount account = new BankAccount(101, "Junaid", new BigDecimal("1000"));
        manager.addAccount(account);
        assertThrows(IllegalArgumentException.class, () -> {
            manager.withdraw(101, new BigDecimal("1500"));
        });
        assertEquals(new BigDecimal("1000"), account.getBalance());
        assertTrue(account.getTransactionHistory().isEmpty());
    }

    @Test
    void transferShouldUpdateBothAccounts() {
        BankAccountManager manager = new BankAccountManager();
        BankAccount account = new BankAccount(101, "Junaid", new BigDecimal("1000"));
        BankAccount account2 = new BankAccount(102, "Khatab", new BigDecimal("500"));
        manager.addAccount(account);
        manager.addAccount(account2);
        manager.transfer(101, 102, new BigDecimal("300"));
        assertEquals(new BigDecimal("700"), account.getBalance());
        assertEquals(new BigDecimal("800"), account2.getBalance());
    }

    @Test
    void depositShouldRecordTransaction() {
        BankAccountManager manager = new BankAccountManager();
        BankAccount account = new BankAccount(101, "Junaid", new BigDecimal("1000"));
        manager.addAccount(account);
        manager.deposit(101, new BigDecimal("200"));
        Transaction transaction = account.getTransactionHistory().getFirst();
        assertEquals(Transaction.TransactionType.DEPOSIT, transaction.getType());
        assertEquals(new BigDecimal("200"), transaction.getAmount());
        assertEquals(1, account.getTransactionHistory().size());
    }

    @Test
    void transferShouldRecordTransactionInBothAccounts() {
        BankAccountManager manager = new BankAccountManager();
        BankAccount account = new BankAccount(101, "Junaid", new BigDecimal("1000"));
        BankAccount account2 = new BankAccount(102, "Khatab", new BigDecimal("500"));
        manager.addAccount(account);
        manager.addAccount(account2);
        manager.transfer(101, 102,  new BigDecimal("300"));
        Transaction transaction = account.getTransactionHistory().getFirst();
        Transaction transaction2 = account2.getTransactionHistory().getFirst();
        assertEquals(Transaction.TransactionType.TRANSFER, transaction.getType());
        assertEquals(Transaction.TransactionType.TRANSFER, transaction2.getType());
        assertEquals(transaction.getTransactionId(), transaction2.getTransactionId());
        assertEquals(1, account.getTransactionHistory().size());
        assertEquals(1, account2.getTransactionHistory().size());
        assertSame(transaction, transaction2);
    }

    @Test
    void failedTransferShouldNotCreateTransaction() {
        BankAccountManager manager = new BankAccountManager();
        BankAccount account = new BankAccount(101, "Junaid", new BigDecimal("1000"));
        BankAccount account2 = new BankAccount(102, "Khatab", new BigDecimal("500"));
        manager.addAccount(account);
        manager.addAccount(account2);
        assertThrows(IllegalArgumentException.class, () -> {
            manager.transfer(101, 102,  new BigDecimal("1500"));
        });
        assertEquals(new BigDecimal("1000"), account.getBalance());
        assertEquals(new BigDecimal("500"), account2.getBalance());
        assertTrue(account.getTransactionHistory().isEmpty());
        assertTrue(account2.getTransactionHistory().isEmpty());
    }

}
