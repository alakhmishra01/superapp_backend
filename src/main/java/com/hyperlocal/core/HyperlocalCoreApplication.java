package com.hyperlocal.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HyperlocalCoreApplication {

    public static void main(String[] args) {
        // Remove the sslmode disable line
        SpringApplication.run(HyperlocalCoreApplication.class, args);
    }
}
