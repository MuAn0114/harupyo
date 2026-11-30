package com.harupyo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class HarupyoApplication {
    public static void main(String[] args) {
        SpringApplication.run(HarupyoApplication.class, args);
    }
}
