package com.example.mykafkaavropoc.producer;

import com.example.mykafkaavropoc.avrodto.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
public class MyKafkaAvroProducer {

    @Value("${topic.name}")
    private String topicName;

    @Autowired
    private KafkaTemplate<String, Employee> stringEmployeeKafkaTemplate; //when to KafkaProducer and when to use KafkaTemplate

    public void send(Employee employee) {
        System.out.println("1-----------------------------------------------------------------------------------------");
        System.out.println("INSIDE SEND METHOD: " + LocalDateTime.now());
        CompletableFuture<SendResult<String, Employee>> future = stringEmployeeKafkaTemplate.send(
                topicName,
                UUID.randomUUID().toString(),
                employee
        ); //ProducerRecord<K, V> producerRecord = new ProducerRecord(topic, key, data);
        future.whenComplete((result, ex) -> {
            if (ex == null) {
                System.out.println("Sent message=[" + employee + "] with offset=[" + result.getRecordMetadata().offset() + "]");
            } else {
                System.out.println("Unable to send message=[" + employee + "] due to : " + ex.getMessage());
            }
        });
        System.out.println("2-----------------------------------------------------------------------------------------");
    }

}
