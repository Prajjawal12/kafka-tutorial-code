package net.javaguides.springboot.EventHandler;

import com.launchdarkly.eventsource.EventHandler;
import com.launchdarkly.eventsource.MessageEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;

// This class must implement the EventHandler interface
public class WikimediaChangesHandler implements EventHandler {

    private static final Logger logger = LoggerFactory.getLogger(WikimediaChangesHandler.class);
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final String topic;

    public WikimediaChangesHandler(String topic, KafkaTemplate<String, String> kafkaTemplate) {
        this.topic = topic;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void onOpen() throws Exception {
        // Called when the connection is successfully opened
        logger.info("Successfully connected to Wikimedia EventStream.");
    }

    @Override
    public void onClosed() throws Exception {
        // Called when the connection is closed
        logger.warn("Wikimedia EventStream connection closed.");
    }

    @Override
    public void onMessage(String event, MessageEvent messageEvent) throws Exception {
        // Called when a new event message is received
        String data = messageEvent.getData();

        // Log the event for visibility
        logger.info("Event Received. Sending to Kafka topic '{}': {}", topic, data);

        // Send the raw JSON data to the Kafka topic
        kafkaTemplate.send(topic, data);
    }

    @Override
    public void onComment(String comment) throws Exception {
        // Called for comments in the stream (usually a keep-alive)
        // logger.debug("Received stream comment: {}", comment);
    }

    @Override
    public void onError(Throwable t) {
        // CRITICAL: Logs connection/stream errors. Check this log if you have issues.
        logger.error("Error in Wikimedia EventStream:", t);
    }
}