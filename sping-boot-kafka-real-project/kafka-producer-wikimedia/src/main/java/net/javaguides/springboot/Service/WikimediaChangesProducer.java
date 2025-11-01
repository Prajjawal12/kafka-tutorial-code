package net.javaguides.springboot.Service;

import com.launchdarkly.eventsource.EventHandler;
import com.launchdarkly.eventsource.EventSource;
import com.launchdarkly.eventsource.MessageEvent;
import net.javaguides.springboot.EventHandler.WikimediaChangesHandler;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
public class WikimediaChangesProducer {
    private static final Logger logger = LoggerFactory.getLogger(WikimediaChangesProducer.class);

    private final KafkaTemplate<String, String> kafkaTemplate;

    public WikimediaChangesProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage() throws InterruptedException {
        String topic = "wikimedia_recentchange";
        EventHandler eventHandler = new WikimediaChangesHandler(topic, kafkaTemplate);
        String url = "https://stream.wikimedia.org/v2/stream/recentchange";

        Map<String, String > headers = new HashMap<>();
        headers.put("User-Agent" , "KafkaProducerApp/1.0 (example@abc.com)");
    EventHandler eventHandler1 = new WikimediaChangesHandler(topic  , kafkaTemplate);
        EventSource eventSource = new EventSource.Builder(eventHandler , URI.create(url)).headers(Headers.of(headers)).build();


        eventSource.start();
        logger.info("Sending wikimeadia changes event");

    }
}