package com.jms.jms.service;

import com.jms.jms.model.Email;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

    @Component
    public class JmsProducer {

        @Autowired
        private final JmsTemplate jmsTemplate;

        public JmsProducer(JmsTemplate jmsTemplate) {
            this.jmsTemplate = jmsTemplate;
        }

        public void sendMessage(String destination, String message) {
            jmsTemplate.convertAndSend(destination, message);
            System.out.println("Sent message to " + destination + ": " + message);
        }
        public void sendEmailMessage(String destination, Email email) {
            jmsTemplate.convertAndSend(destination, email);
            System.out.println("Sent message to " + destination + ": " + email);
        }

    }

