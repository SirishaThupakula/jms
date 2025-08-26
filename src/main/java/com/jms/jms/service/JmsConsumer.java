package com.jms.jms.service;

import com.jms.jms.model.Email;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class JmsConsumer {

    @JmsListener(destination = "myQueue",containerFactory = "myFactory")
    public void receiveMessage(String message) {
        System.out.println("Received message: " + message);
    }

    @JmsListener(destination = "myEmailQueue", containerFactory = "myFactory")
    public void receiveMessageFromEmail(Email email) {
        System.out.println("Listener triggered");
        System.out.println("Received <" + email + ">");
    }
}
