package com.example.demo.data_stream.rest;

import com.example.demo.data_stream.service.KafkaProducerService;
import com.example.demo.data_stream.util.ApplicationProperties;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/ping")
@Log4j2
public class PingController {

    private final KafkaProducerService kafkaProducerService;
    private final ApplicationProperties applicationProperties;

    @GetMapping("")
    public ResponseEntity<Object> produceTransaction(){
        try {
            kafkaProducerService.produceKafkaMessage(
                    applicationProperties.getJalin().getKafka().getUserLogTopic(),
                    "ping",
                    "ping"
            );
            log.info("someone try to access");
        } catch (Exception e){
            e.printStackTrace();
        }

        return ResponseEntity.ok("");
    }

    @PostMapping("")
    public ResponseEntity<Object> pingCheck(){
        try {
            kafkaProducerService.produceKafkaMessage(
                    applicationProperties.getJalin().getKafka().getUserLogTopic(),
                    "ping",
                    "ping"
            );
            log.info("processing data");
            Thread.sleep(2000);
            log.info("data processed successfully");
        } catch (Exception e){
            e.printStackTrace();
        }

        return ResponseEntity.ok("success");
    }
}
