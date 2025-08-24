package com.example.mcpsupport.client;

import com.example.mcpsupport.dto.StackOverflowResult;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class StackOverflowClient {

    private final WebClient webClient;

    public StackOverflowClient(WebClient.Builder builder) {
        this.webClient = builder.baseUrl("https://api.stackexchange.com/2.3").build();
    }

    public Mono<StackOverflowResult> search(String query) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/search/advanced")
                        .queryParam("order", "desc")
                        .queryParam("sort", "relevance")
                        .queryParam("q", query)
                        .queryParam("site", "stackoverflow")
                        .build())
                .retrieve()
                .bodyToMono(StackOverflowResult.class);
    }
}
