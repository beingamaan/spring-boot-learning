package org.example;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Service
@Scope("singleton")
public class PaymentService {

    public PaymentService() {
        System.out.println("1. Constructor called: Object created");
    }

    @PostConstruct
    public void initialize() {
        System.out.println("2. PostConstruct: Bean initialized");
    }

    public void makePayment() {
        System.out.println("3. Payment processing...");
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("4. PreDestroy: Bean destroyed");
    }
}
