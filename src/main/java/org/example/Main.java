package org.example;


import org.example.payment.PaymentService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//        OrderService order = context.getBean(OrderService.class);
//        order.OrderPlaced();
//        cardService cardService = new cardService();
//        cardService.addToCart();
//        User user = context.getBean(User.class);
//        System.out.println(user.getUsername());
//          cardService cart = context.getBean(cardService.class);
//          cart.addToCart();
        OrderService orderService = context.getBean(OrderService.class);
        orderService.OrderPlaced();



        }
    }
