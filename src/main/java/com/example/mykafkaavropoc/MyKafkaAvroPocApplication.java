package com.example.mykafkaavropoc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyKafkaAvroPocApplication {

//    Confluent Kafka Server    : 9092
//    Confluent Schema Registry : 8081
//    Confluent Control Center  : 9021 (Optional Server)

    public static void main(String[] args) {
        SpringApplication.run(MyKafkaAvroPocApplication.class, args);
    }

}
