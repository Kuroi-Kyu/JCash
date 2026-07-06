package model;

import java.time.LocalDateTime;

public class Transaction {

    private long id;
    private String type;
    private double amount;
    private String details;
    private LocalDateTime dateTime;

    public Transaction() {
    }

    public Transaction(long id,
                       String type,
                       double amount,
                       String details,
                       LocalDateTime dateTime) {

        this.id = id;
        this.type = type;
        this.amount = amount;
        this.details = details;
        this.dateTime = dateTime;
    }

    public long getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getDetails() {
        return details;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }
}