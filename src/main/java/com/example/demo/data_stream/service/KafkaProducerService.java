package com.example.demo.data_stream.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class KafkaProducerService {

//    private final KafkaTemplate<String,Object> kafkaTemplate;

    public void produceKafkaMessage(String topic, String key, String message){
        try {
//            kafkaTemplate.send(topic, key, message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
