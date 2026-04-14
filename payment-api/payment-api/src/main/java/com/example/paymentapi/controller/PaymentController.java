package com.example.paymentapi.controller;

import com.example.paymentapi.dto.Payment;
import com.example.paymentapi.dto.PaymentResponse;
import com.example.paymentapi.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @GetMapping("/payments/{userId}")
    public PaymentResponse getPaymentsByUserId(@PathVariable String userId) {
        return paymentService.getPaymentsByUserId(userId);
    }

    @PostMapping("/payments")
    public PaymentResponse createPayment(@RequestBody Payment payment) {
        return paymentService.createPayment(payment);
    }
}
