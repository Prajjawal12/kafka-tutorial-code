package net.javaguides.springboot.kafka;

import net.javaguides.springboot.payload.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
public class JsonKakfaProducer {
    private static final Logger logger = LoggerFactory.getLogger(JsonKakfaProducer.class);

    private KafkaTemplate<String, User> kafkaTemplate;
    @Value("${spring.kafka.topic-json.name}")
    private String jsonTopicName;
    public JsonKakfaProducer(KafkaTemplate<String,User> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

   public void sendMessage(User data ) {
        Message<User> message = MessageBuilder.withPayload(data).setHeader(KafkaHeaders.TOPIC , jsonTopicName ).build();
        logger.info(String.format("Message sent %s" , data.toString()));
        kafkaTemplate.send(message);

    }

}
