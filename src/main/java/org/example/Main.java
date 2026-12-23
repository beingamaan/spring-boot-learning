package org.example;

public class Main {

    public static void main(String[] args) {

        OrderRepository repository =
                new PostgreSQLOrderRepository();

        OrderService service =
                new OrderService(repository);

        service.placeOrder();
    }
}
