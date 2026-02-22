package com.kafka.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/producer")
public class ProducerController {
    private final KafkaProducerService kafkaProducerService;

    @Autowired
    public ProducerController(KafkaProducerService kafkaProducerService) {
        this.kafkaProducerService = kafkaProducerService;
    }

    @PostMapping("/send")
    public ResponseEntity<String> sendMessage(@RequestParam String topic, @RequestParam String message) {
        kafkaProducerService.sendMessage(topic, message);
        return ResponseEntity.ok("Message sent to topic '" + topic + "'");
    }

    @GetMapping("/test")
    public ResponseEntity<String> test(@RequestParam String message) {
        return ResponseEntity.ok("Message sent to topic '" + message + "'");
    }
}

