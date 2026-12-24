package org.example;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

@Repository
@Primary
public class MySQLOrderRepository implements OrderRepository {

    @Override
    public void saveOrder() {
        System.out.println("Order saved in MySQL");
    }
}
