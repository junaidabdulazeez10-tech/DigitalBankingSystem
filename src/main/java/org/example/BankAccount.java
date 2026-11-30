package org.example;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class BankAccount {
    private final int accountId;
    private final String owner;
    private BigDecimal balance;

    private final ArrayList<Transaction> transactionHistory = new ArrayList<>();


    public BankAccount(int accountId, String owner, BigDecimal balance) {
        if (accountId <= 0 || owner == null || owner.isBlank() || balance == null ||
                balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Invalid account");
        }
        this.accountId = accountId;
        this.owner = owner;
        this.balance = balance;
    }

    @JsonCreator
    public BankAccount(@JsonProperty("accountId") int accountId, @JsonProperty("owner") String owner,
                       @JsonProperty("balance") BigDecimal balance,
                       @JsonProperty("transactionHistory") List<Transaction> transactionHistory) {

        this(accountId, owner, balance);
        if (transactionHistory == null) throw new IllegalArgumentException("Transaction history cannot be null!");

        for (Transaction transaction : transactionHistory) {
            addTransaction(transaction);
        }
    }

    public String getOwner() {
        return owner;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "accountId=" + accountId +
                ", owner='" + owner + '\'' +
                ", balance=" + balance +
                ", transactionHistory=" + transactionHistory +
                '}';
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public int getAccountId() {
        return accountId;
    }

    public void deposit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Amount must be Positive!");
        balance = balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0 || amount.compareTo(balance) > 0)
            throw new IllegalArgumentException("Amount must be Positive or insufficient funds!");
        balance = balance.subtract(amount);
    }

    public void addTransaction(Transaction transaction) {
        if (transaction == null) throw new IllegalArgumentException("Something went wrong!");
        if (!Objects.equals(transaction.getToAccountId(), this.accountId) &&
                !Objects.equals(transaction.getFromAccountId(), this.accountId))
            throw new IllegalArgumentException("Transaction does not belong to this account!");
        transactionHistory.add(transaction);
    }

    public List<Transaction> getTransactionHistory() {
        return List.copyOf(transactionHistory);
    }
}
