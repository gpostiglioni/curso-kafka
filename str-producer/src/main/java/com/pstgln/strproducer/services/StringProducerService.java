package com.pstgln.strproducer.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Log4j2
@RequiredArgsConstructor
@Service
public class StringProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public void sendMessage(String message) {
        CompletableFuture<SendResult<String, String>> future = kafkaTemplate.send("str-topic", message);

        future.whenComplete((response, exception) -> {
            if(response != null) {
                log.info("Message was sent with success: {}", message);
                log.info(
                        "Partition {}, Offset {}",
                        response.getRecordMetadata().partition(),
                        response.getRecordMetadata().offset());
            } else {
                log.error("Error sending message");
            }
        });
    }

}

