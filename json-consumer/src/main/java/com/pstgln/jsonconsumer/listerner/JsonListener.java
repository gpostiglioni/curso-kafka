package com.pstgln.jsonconsumer.listerner;

import com.pstgln.jsonconsumer.model.Payment;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Log4j2
@Component
public class JsonListener {

    @KafkaListener(
            topics = "payment-topic",
            groupId = "create-group",
            containerFactory = "jsonContainerFactory")
    public void antiFraude(@Payload Payment payment) {
        log.info("Recebido pagamento {}", payment.toString());
        try {
            log.info("Validando fraude...");
            Thread.sleep(10000);
            log.info("Compra aprovada...");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @KafkaListener(
            topics = "payment-topic",
            groupId = "pdf-group",
            containerFactory = "jsonContainerFactory")
    public void geradorDePdf() {
        try {
            log.info("Gerando PDF...");
            Thread.sleep(2000);
            log.info("");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @KafkaListener(
            topics = "payment-topic",
            groupId = "email-group",
            containerFactory = "jsonContainerFactory")
    public void enviarEmail() {
        try {
            log.info("Enviando email confirmação...");
            Thread.sleep(2000);
            log.info("");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
