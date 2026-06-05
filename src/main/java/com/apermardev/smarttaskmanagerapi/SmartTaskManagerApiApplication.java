package com.apermardev.smarttaskmanagerapi;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SmartTaskManagerApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartTaskManagerApiApplication.class, args);
    }

    @PostConstruct
    public void test() {
        System.out.println("DB URL: " +
                System.getProperty("spring.datasource.url"));
    }
}
