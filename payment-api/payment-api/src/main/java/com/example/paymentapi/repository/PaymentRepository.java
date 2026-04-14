package com.example.paymentapi.repository;
import com.example.paymentapi.entity.PaymentDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PaymentRepository extends MongoRepository<PaymentDocument, String> {
    List<PaymentDocument> findByUserId(String userId);
}
