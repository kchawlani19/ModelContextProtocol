package com.example.mcpsupport.controller;

import com.example.mcpsupport.dto.StackOverflowResult;
import com.example.mcpsupport.service.SearchService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/search")
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping
    public Mono<StackOverflowResult> search(@RequestParam String query) {
        return searchService.searchStackOverflow(query);
    }
}
