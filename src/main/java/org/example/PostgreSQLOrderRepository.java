package org.example;

import org.springframework.stereotype.Repository;

@Repository
public class PostgreSQLOrderRepository implements OrderRepository {

    @Override
    public void saveOrder() {
        System.out.println("Order saved in PostgreSQL");
    }
}
