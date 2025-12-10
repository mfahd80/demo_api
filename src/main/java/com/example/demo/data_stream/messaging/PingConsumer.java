package com.example.demo.data_stream.messaging;

import com.example.demo.data_stream.service.UserLogService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@Component
@Slf4j
public class PingConsumer {

    private final UserLogService userLogService;

//    @KafkaListener(topics = "#{'${jalin.kafka.user-log-topic}'}", groupId = "#{'${jalin.kafka.user-log-group}'}")
    public void consume(String message){
        try {
            log.info("Kafka Ping : " + message);
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
