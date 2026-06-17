package com.its.analisirest.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

// ===================================================================
// CONFIGURAZIONE: Creazione del Client HTTP (RestClient)
// ===================================================================
@Configuration
class RestClientConfig {

    @Bean
    public RestClient restClient() {
        // Creiamo e registriamo un bean di RestClient configurato sull'URL base del Servizio Prodotti (8080)
        return RestClient.builder()
                .baseUrl("http://localhost:8080")
                .build();
    }
}