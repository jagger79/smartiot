package cz.osslite.smartiot.zigbee.core;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

@SpringBootApplication
public class SmartIoTApplication {
    static void main(String[] args) {
        new SpringApplicationBuilder(SmartIoTApplication.class)
                .run(args);
    }
}
