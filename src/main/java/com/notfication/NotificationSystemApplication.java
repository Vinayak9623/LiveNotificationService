package com.notfication;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NotificationSystemApplication {

    private static final Logger log = LoggerFactory.getLogger(NotificationSystemApplication.class);

    public static void main(String[] args) {
		SpringApplication.run(NotificationSystemApplication.class, args);

        log.info("welcome to notification system");
	}

}
