package org.example;

import org.example.payment.PaymentService;
import org.example.payment.card;
import org.example.payment.jazzCash;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan
public class AppConfig {
    @Bean
    public User createUser(){
        return new User("Awais","Awais12");
    }
    @Bean
    public cardService cardService(){
        return new cardService();
    }
    @Bean
    @Qualifier
    public PaymentService createCardPayment(){
        return new card();
    }
    @Bean
    @Qualifier
    public PaymentService createJazzCardPayment(){
        return new jazzCash();
    }

    @Bean
    public OrderService createOrderService(@Qualifier("createJazzCardPayment") PaymentService paymentService){
        return new OrderService(paymentService);
    }
}
