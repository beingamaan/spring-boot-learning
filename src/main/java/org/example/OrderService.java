package org.example;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(
            @Qualifier("postgreSQLOrderRepository")
            OrderRepository repository) {

        this.repository = repository;
    }

    public void placeOrder() {
        repository.saveOrder();
    }
}