package com.example.mykafkaavropoc.controller;

import com.example.mykafkaavropoc.avrodto.Employee;
import com.example.mykafkaavropoc.producer.MyKafkaAvroProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EventController {

    @Autowired
    private MyKafkaAvroProducer producer;

    @PostMapping("/events")
    public String sendMessage(@RequestBody Employee employee) {
        producer.send(employee);
        return "message published !";
    }

    @GetMapping("/dummy")
    public String dummy() {
        return new Employee().toString();
    }

}
