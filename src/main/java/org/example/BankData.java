package org.example;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

public class BankData {

    private final Map<Integer, BankAccount> accounts;
    private final int nextTransactionId;

    @JsonCreator
    public BankData(@JsonProperty("accounts") Map<Integer, BankAccount> accounts,
                    @JsonProperty("nextTransactionId") int nextTransactionId) {
        this.accounts = Map.copyOf(accounts);
        this.nextTransactionId = nextTransactionId;
    }

    public Map<Integer, BankAccount> getAccounts() {
        return accounts;
    }

    public int getNextTransactionId() {
        return nextTransactionId;
    }

    @Override
    public String toString() {
        return "BankData{" +
                "accounts=" + accounts +
                ", nextTransactionId=" + nextTransactionId +
                '}';
    }
}
