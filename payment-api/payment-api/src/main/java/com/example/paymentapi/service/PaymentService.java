package com.example.paymentapi.service;

import com.example.paymentapi.dto.Payment;
import com.example.paymentapi.dto.PaymentData;
import com.example.paymentapi.dto.PaymentResponse;
import com.example.paymentapi.entity.PaymentDocument;
import com.example.paymentapi.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    public PaymentResponse createPayment(Payment payment) {
        PaymentDocument doc = new PaymentDocument();
        doc.setUserId(payment.getUserId());
        doc.setAmount(payment.getAmount());
        doc.setStatus(payment.getStatus());
        PaymentDocument saved = paymentRepository.save(doc);

        Payment savedPayment = new Payment(saved.getId(), saved.getAmount(), saved.getStatus());
        savedPayment.setUserId(saved.getUserId());
        PaymentData paymentData = new PaymentData(saved.getUserId(), 1, List.of(savedPayment));
        return new PaymentResponse("SUCCESS", "Payment saved", paymentData);
    }

    public PaymentResponse getPaymentsByUserId(String userId) {
        List<PaymentDocument> documents = paymentRepository.findByUserId(userId);

        List<Payment> payments = documents.stream()
                .map(doc -> new Payment(doc.getId(), doc.getAmount(), doc.getStatus()))
                .collect(Collectors.toList());

        PaymentData paymentData = new PaymentData(userId, payments.size(), payments);
        return new PaymentResponse("SUCCESS", "Payments fetched", paymentData);
    }
}
