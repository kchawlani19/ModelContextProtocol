package com.example.mcpsupport.service;

import com.example.mcpsupport.client.StackOverflowClient;
import com.example.mcpsupport.dto.StackOverflowResult;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class SearchService {

    private final StackOverflowClient stackOverflowClient;

    public SearchService(StackOverflowClient stackOverflowClient) {
        this.stackOverflowClient = stackOverflowClient;
    }

    public Mono<StackOverflowResult> searchStackOverflow(String query) {
        return stackOverflowClient.search(query);
    }
}
