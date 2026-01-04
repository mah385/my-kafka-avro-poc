package com.example.mykafkaavropoc.consumer;

import com.example.mykafkaavropoc.avrodto.Employee;
import io.confluent.kafka.serializers.KafkaAvroSerializerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class MyKafkaAvroConsumer {

    @KafkaListener(
            topics = "${topic.name}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void consumer(ConsumerRecord<String, Employee> employeeConsumerRecord) {
        System.out.println("3-----------------------------------------------------------------------------------------");
        System.out.println("INSIDE CONSUMER METHOD: " + LocalDateTime.now());
        String key = employeeConsumerRecord.key();
        Employee employee = employeeConsumerRecord.value();
        System.out.println("key: " + key + " --- " + "employee: " + employee);
        System.out.println("4-----------------------------------------------------------------------------------------");
    }

}
