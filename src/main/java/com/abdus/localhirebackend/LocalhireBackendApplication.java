package com.abdus.localhirebackend;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.Map;

@SpringBootApplication
public class LocalhireBackendApplication {


    public static void main(String[] args) {

        System.out.println("DB_URL exists: " +
                (System.getenv("DB_URL") != null));

        System.out.println("DB_USERNAME: " +
                System.getenv("DB_USERNAME"));
        SpringApplication.run(LocalhireBackendApplication.class, args);

    }

}
