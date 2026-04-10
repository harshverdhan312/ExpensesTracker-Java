package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Expense{
    private double amount;
    private String category;
    private LocalDateTime timestamp;

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");
    //constructors
    public Expense(double amount,String category,LocalDateTime timestamp){
            this.amount = amount;
            this.category = category;
            this.timestamp = timestamp;
    }

    //getters
    public double getAmount() {
        return amount;
    }
    public String getCategory() {
        return category;
    }
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    //setters
    public void setAmount(double amount) {
        this.amount = amount;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "Expense [amount=" + amount + ", category=" + category + ", timestamp=" + timestamp.format(formatter) + "]";
    }
    
}
