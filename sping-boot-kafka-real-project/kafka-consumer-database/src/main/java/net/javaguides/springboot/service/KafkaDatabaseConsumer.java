package net.javaguides.springboot.service;


import net.javaguides.springboot.entity.WikiMediaDatabase;
import net.javaguides.springboot.repository.WikimediaDataRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaDatabaseConsumer {


    private static final Logger logger = LoggerFactory.getLogger(KafkaDatabaseConsumer.class);
    @Autowired
    private WikimediaDataRepo wikimediaDataRepo;

    @KafkaListener( topics = "wikimedia_recentchange" , groupId = "myGroup" )
    public void consume(String eventMessage) {
        logger.info(String.format("Message consumed -> %s" , eventMessage));

        WikiMediaDatabase wikiMediaDatabase = new WikiMediaDatabase();
        wikiMediaDatabase.setWikiEventData(eventMessage);

        wikimediaDataRepo.save(wikiMediaDatabase);

    }
}
