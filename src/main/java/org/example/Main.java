package org.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("org.example");

        PaymentService service1 =
                context.getBean(PaymentService.class);

        PaymentService service2 =
                context.getBean(PaymentService.class);

        PaymentService service3 =
                context.getBean(PaymentService.class);

        System.out.println("Same object? " + (service1 == service2));
        System.out.println("Same object? " + (service2 == service3));

        context.close();
    }
}