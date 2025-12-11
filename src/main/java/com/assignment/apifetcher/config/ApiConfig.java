package com.assignment.apifetcher.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import java.time.Duration;

@Configuration
public class ApiConfig {

    private static final String BASE_URL = "https://jsonplaceholder.typicode.com";

    
    @Bean
    public RestClient jsonPlaceholderRestClient() {
        return RestClient.builder()
                .baseUrl(BASE_URL)
                // Set a timeout to handle potential network stalls (Timeouts)
                .requestFactory(new org.springframework.http.client.SimpleClientHttpRequestFactory() {
                    @Override
                    public void setConnectTimeout(Duration connectTimeout) {
                        super.setConnectTimeout(Duration.ofSeconds(5));
                    }
                    @Override
                    public void setReadTimeout(Duration readTimeout) {
                        super.setReadTimeout(Duration.ofSeconds(5));
                    }
                })
                .build();
    }
}
