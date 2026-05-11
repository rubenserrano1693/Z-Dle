package com.zdle.demo.configuracion;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClienteConfig {

    @Value("${dragonball.api.base-url}")
    private String baseUrl;

    @Bean
    public WebClient dragonBallWebClient() {
        return WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }
}
