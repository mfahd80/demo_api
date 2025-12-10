package com.example.demo.data_stream.util;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@ConfigurationProperties
@Component
public class ApplicationProperties {

    private Jalin jalin;

    @Data
    public static class Jalin{
        private Kafka kafka;

        @Data
        public static class Kafka{
            private String userLogGroup;
            private String userLogTopic;
        }
    }

}
