package com.clubmgmtsys;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableMongoRepositories(basePackages = "com.clubmgmtsys.repository.mongo")
public class DbMigrationApp {
    public static void main(String[] args) {
        SpringApplication.run(DbMigrationApp.class, args);
    }
}
