package org.example.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

//@Component
//@Qualifier("cp")
public class card implements PaymentService {
    @Override
    public void pay() {
        System.out.println("payment via card");
    }
}
