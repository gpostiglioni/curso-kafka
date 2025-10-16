package com.pstgln.strconsumer.listeners;

import com.pstgln.strconsumer.listeners.custom.StringConsumerCustomListener;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Log4j2
@Component
public class StringConsumerListener {

    @StringConsumerCustomListener(groupId = "group-1")
    public void mensagem(String message) {
        log.info("MENSAGEM ::: {}", message);
        throw new IllegalArgumentException("EXCEPTION...");
    }

    @StringConsumerCustomListener(groupId = "group-1")
    public void logSistema(String message) {
        log.info("LOG ::: {}", message);
    }

    @KafkaListener(
            groupId = "group-2",
            topics = "str-topic",
            containerFactory = "validMessageContainerFactory")
    public void info(String message) {
        log.info("HISTORY ::: {}", message);
    }

}
