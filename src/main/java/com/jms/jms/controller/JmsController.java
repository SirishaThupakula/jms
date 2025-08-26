package com.jms.jms.controller;

import com.jms.jms.model.Email;
import com.jms.jms.service.JmsProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JmsController
{
    @Autowired
    private JmsProducer jmsProducer;

    @GetMapping("/send")
    public void sendMessage(){
        jmsProducer.sendMessage("myQueue","first Jms message");

    }
    @GetMapping("/Email")
    public void sendEmailMessage(@RequestParam String to,@RequestParam String message){

        jmsProducer.sendEmailMessage("myEmailQueue",new Email(to,message));

    }
}
