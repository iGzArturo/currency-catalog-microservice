package com.scotiabank.consul.config;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;
@Configuration
@EnableMongoRepositories(basePackages = "com.scotiabank.currencycatalog.repository")
@EnableMongoAuditing
public class MongoConfig {
    // Configuración adicional de MongoDB si es necesaria
}