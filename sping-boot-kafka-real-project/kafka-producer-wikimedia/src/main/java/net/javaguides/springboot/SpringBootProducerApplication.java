package net.javaguides.springboot;

import net.javaguides.springboot.Service.WikimediaChangesProducer;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.concurrent.TimeUnit;

@SpringBootApplication
public class SpringBootProducerApplication implements CommandLineRunner {

    private final WikimediaChangesProducer wikimediaChangesProducer;

    // Use constructor injection for the service
    public SpringBootProducerApplication(WikimediaChangesProducer wikimediaChangesProducer) {
        this.wikimediaChangesProducer = wikimediaChangesProducer;
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringBootProducerApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // 1. Start the event source in a background thread
        wikimediaChangesProducer.sendMessage();

        System.out.println("Wikimedia Producer started. Application is now waiting for events...");

        // 2. KEEP THE MAIN THREAD ALIVE
        // The EventSource runs in a background thread. We must keep the main thread
        // from exiting so the application continues to run.
        // Waiting for Integer.MAX_VALUE days is effectively forever.
        TimeUnit.DAYS.sleep(Integer.MAX_VALUE);
    }
}