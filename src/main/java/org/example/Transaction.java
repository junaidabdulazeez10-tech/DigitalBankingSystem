package org.example;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "transactionId"
)
public class Transaction {

    public enum TransactionType {
        DEPOSIT,
        WITHDRAWAL,
        TRANSFER
    }

    private final int transactionId;
    private final TransactionType type;
    private final Integer fromAccountId;
    private final Integer toAccountId;
    private final BigDecimal amount;
    private final LocalDateTime date;

    @JsonCreator
    public Transaction(@JsonProperty("transactionId") int transactionId,
                       @JsonProperty("type") TransactionType type,
                       @JsonProperty("fromAccountId") Integer fromAccountId,
                       @JsonProperty("toAccountId") Integer toAccountId,
                       @JsonProperty("amount") BigDecimal amount,
                       @JsonProperty("date") LocalDateTime date) {

        if (transactionId <= 0 || type == null || amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0 || date == null) {
            throw new IllegalArgumentException("Something went wrong!");
        }

        switch (type) {
            case DEPOSIT:
                if (fromAccountId != null) throw new IllegalArgumentException("This must be null!");
                if (toAccountId == null || toAccountId <= 0)
                    throw new IllegalArgumentException("Invalid destination account ID");
                break;

            case WITHDRAWAL:
                if (toAccountId != null) throw new IllegalArgumentException("This must be null!");
                if (fromAccountId == null || fromAccountId <= 0)
                    throw new IllegalArgumentException("Invalid account ID");
                break;

            case TRANSFER:
                if (fromAccountId == null || toAccountId == null ||
                        fromAccountId.equals(toAccountId) || fromAccountId <= 0 || toAccountId <= 0)
                    throw new IllegalArgumentException("IDs are invalid!");
                break;
        }

        this.transactionId = transactionId;
        this.type = type;
        this.fromAccountId = fromAccountId;
        this.toAccountId = toAccountId;
        this.amount = amount;
        this.date = date;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public TransactionType getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId=" + transactionId +
                ", type=" + type +
                ", fromAccountId=" + fromAccountId +
                ", toAccountId=" + toAccountId +
                ", amount=" + amount +
                ", date=" + date +
                '}';
    }

    public Integer getFromAccountId() {
        return fromAccountId;
    }

    public Integer getToAccountId() {
        return toAccountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getDate() {
        return date;
    }
}
