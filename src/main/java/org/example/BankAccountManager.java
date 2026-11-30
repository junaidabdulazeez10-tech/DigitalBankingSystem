package org.example;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class BankAccountManager {
    private final HashMap<Integer, BankAccount> accounts = new HashMap<>();
    private int nextTransactionId = 1;

    public void addAccount(BankAccount account) {
        if (account == null) throw new IllegalArgumentException("Account is not defined!");
        if (accounts.containsKey(account.getAccountId())) {
            throw new IllegalArgumentException("User with the: " + account.getAccountId() + "already exists!");
        }
        accounts.put(account.getAccountId(), account);
        System.out.println("Account added Successfully!");
    }

    public BankAccount findAccount(int accountId) {
        if (!accounts.containsKey(accountId)) throw new IllegalArgumentException("Account not Found!");
        return accounts.get(accountId);
    }

    public void transfer(int fromAccountId, int toAccountId, BigDecimal amount) {

        BankAccount sender = findAccount(fromAccountId);
        BankAccount receiver = findAccount(toAccountId);
        boolean withdrawn = false;

        if (fromAccountId == toAccountId) throw new IllegalArgumentException("You can't Transfer to your self!");
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Amount must be Positive!");
        if (amount.compareTo(sender.getBalance()) > 0)
            throw new IllegalArgumentException("Amount is more than the Balance!");

        try {
            Transaction transaction = new Transaction(counter(),
                    Transaction.TransactionType.TRANSFER, fromAccountId, toAccountId, amount, LocalDateTime.now());
            sender.withdraw(amount);
            withdrawn = true;
            receiver.deposit(amount);
            sender.addTransaction(transaction);
            receiver.addTransaction(transaction);
            System.out.println("Amount transferred Successfully!");
        } catch (RuntimeException e) {
            if (withdrawn) sender.deposit(amount);
            throw e;
        }
    }

    public void deposit(int accountId, BigDecimal amount) {
        BankAccount account = findAccount(accountId);
        Transaction transaction = new Transaction(counter(), Transaction.TransactionType.DEPOSIT,
                null, account.getAccountId(), amount, LocalDateTime.now());
        account.deposit(amount);
        account.addTransaction(transaction);
    }

    public void withdraw(int accountId, BigDecimal amount) {
        BankAccount account = findAccount(accountId);
        Transaction transaction = new Transaction(counter(), Transaction.TransactionType.WITHDRAWAL,
                account.getAccountId(), null, amount, LocalDateTime.now());
        account.withdraw(amount);
        account.addTransaction(transaction);
    }

    private int counter() {
        return nextTransactionId++;
    }

    public BankData exportData() {
        return new BankData(accounts, nextTransactionId);
    }

    public void importData(BankData data) {
        if (data == null) throw new IllegalArgumentException("Data cannot be null!");


        int importedTransactionId = data.getNextTransactionId();
        if(importedTransactionId <= 0) throw new IllegalArgumentException("Negative Transaction ID!");

        Map<Integer, BankAccount> importedData = data.getAccounts();

        for (Map.Entry<Integer, BankAccount> entry : importedData.entrySet()) {
             if(entry.getKey() != entry.getValue().getAccountId()) throw new IllegalArgumentException("ID don't match!");
             for(Transaction transaction :  entry.getValue().getTransactionHistory()) {
                 if(transaction.getTransactionId() >= importedTransactionId)
                     throw new IllegalArgumentException("Duplicate or Invalid Transaction ID!");
             }
        }
        accounts.clear();
        accounts.putAll(importedData);
        this.nextTransactionId = importedTransactionId;
    }
}
