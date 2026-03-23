package com.example.acme.acme_api.config;

// config/WebClientConfig.java

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient webClient() {
        return WebClient.builder()
                .baseUrl("https://run.mocky.io")
                .defaultHeader("Content-Type", "application/xml")
                .defaultHeader("Accept", "application/xml")
                .build();
    }
}