package com.gabriel.pss.kafka;

import com.gabriel.pss.payload.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class JsonKafkaConsumer {
    private static final Logger LOGGER = LoggerFactory.getLogger(JsonKafkaConsumer.class);

    private KafkaTemplate<String, Order> kafkaTemplate;

    @KafkaListener(topics = "pss_order", groupId = "myGroup")
    public void consume(Order order) {
        LOGGER.info(String.format("Json message -> %s", order.toString()));
    }
}
