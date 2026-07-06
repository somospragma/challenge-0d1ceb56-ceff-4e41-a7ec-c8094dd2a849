package com.example.eda.infrastructure;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class ExternalServiceClient {

    private final WebClient webClient;

    public ExternalServiceClient(WebClient.Builder webClientBuilder, @Value("${external.service.url}") String externalServiceUrl) {
        this.webClient = webClientBuilder.baseUrl(externalServiceUrl).build();
    }

    public Mono<String> callExternalService() {
        return webClient.get()
               .retrieve()
               .bodyToMono(String.class);
    }
}