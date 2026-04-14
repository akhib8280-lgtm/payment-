package com.example.paymentapi.dto;

public class Payment
{
   private String id;
   private String userId;
   private int amount;
   private String status;

    public Payment(String id, int amount, String status) {
        this.id = id;
        this.amount = amount;
        this.status = status;
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
