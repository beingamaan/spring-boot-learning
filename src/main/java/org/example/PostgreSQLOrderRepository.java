package org.example;

public class PostgreSQLOrderRepository implements OrderRepository {

    @Override
    public void saveOrder() {
        System.out.println("Order saved in PostgreSQL");
    }
}
