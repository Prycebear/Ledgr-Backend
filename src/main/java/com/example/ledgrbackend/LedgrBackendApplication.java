package com.example.ledgrbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class LedgrBackendApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context =
                SpringApplication.run(LedgrBackendApplication.class, args);

        Environment env = context.getEnvironment();

        System.out.println("DB URL = " + env.getProperty("spring.datasource.url"));
        System.out.println("DB USER = " + env.getProperty("spring.datasource.username"));
        System.out.println("DB PASS = " + env.getProperty("spring.datasource.password"));
    }
}
