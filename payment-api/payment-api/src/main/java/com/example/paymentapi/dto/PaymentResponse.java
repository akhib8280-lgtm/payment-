package com.example.paymentapi.dto;

public class PaymentResponse
{
    private String status;
    private String message;
    private PaymentData data;

    public PaymentResponse(String status, String message, PaymentData data) {
        this.status = status;
        this.message = message;
        this.data = data;
    }
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public PaymentData getData() {
        return data;
    }

    public void setData(PaymentData data) {
        this.data = data;
    }
}
