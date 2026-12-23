package org.example;

public class MySQLOrderRepository implements OrderRepository {

    @Override
    public void saveOrder() {
        System.out.println("Order saved in MySQL");
    }
}
