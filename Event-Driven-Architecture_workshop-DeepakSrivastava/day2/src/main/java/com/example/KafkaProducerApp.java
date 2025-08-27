package com.example;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Properties;
import java.util.concurrent.TimeUnit;

public class KafkaProducerApp {

    public static void main(String[] args) throws Exception {
        Properties props = new Properties();
        props.put("bootstrap.servers", "localhost:9092");
        props.put("key.serializer", StringSerializer.class.getName());
        props.put("value.serializer", StringSerializer.class.getName());

        KafkaProducer<String, String> producer = new KafkaProducer<>(props);
        String topic = "demo-topic";
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            for (int i = 0; i < 10; i++) {
                String eventType = (i % 2 == 0) ? "user_login" : "product_view";
                String userId = "user_" + i;
                String message = objectMapper.writeValueAsString(new Event(eventType, userId));

                producer.send(new ProducerRecord<>(topic, Integer.toString(i), message));
                System.out.println("Sent message: " + message);
                TimeUnit.SECONDS.sleep(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            producer.close();
        }
    }
}

class Event {
    public String event;
    public String user_id;

    public Event(String event, String user_id) {
        this.event = event;
        this.user_id = user_id;
    }

    // Default constructor for Jackson
    public Event() {}
}