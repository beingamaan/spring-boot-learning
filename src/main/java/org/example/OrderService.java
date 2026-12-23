package org.example;

public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public void placeOrder() {

        System.out.println("Placing order...");

        repository.saveOrder();
    }
}
