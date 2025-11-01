package net.javaguides.springboot.controller;


import net.javaguides.springboot.kafka.JsonKakfaProducer;
import net.javaguides.springboot.payload.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/kafka")
public class JsonMessageController {


    private JsonKakfaProducer kafkaProducer;
    public JsonMessageController(JsonKakfaProducer jsonKakfaProducer) {
        this.kafkaProducer = jsonKakfaProducer;
    }

    @PostMapping("/publish")
    public ResponseEntity<String> publish(@RequestBody User user) {
        kafkaProducer.sendMessage(user);

        return ResponseEntity.ok("JSON Message sent to kafka topic");
    }

}
