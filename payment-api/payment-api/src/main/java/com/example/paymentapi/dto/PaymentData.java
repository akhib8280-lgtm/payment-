package com.example.paymentapi.dto;

import java.util.List;

public class PaymentData
{
    private String userId;
    private int totalPayments;
    private List<Payment> payments;

    public PaymentData(String userId, int totalPayments, List<Payment> payments)
    {
        this.userId = userId;
        this.totalPayments = totalPayments;
        this.payments = payments;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public int getTotalPayments() {
        return totalPayments;
    }

    public void setTotalPayments(int totalPayments) {
        this.totalPayments = totalPayments;
    }

    public List<Payment> getPayments() {
        return payments;
    }

    public void setPayments(List<Payment> payments) {
        this.payments = payments;
    }
}
