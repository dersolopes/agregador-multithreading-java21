package com.example.agregador_multithreading_java21.controller;

import com.example.agregador_multithreading_java21.service.TravelAggregatorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.util.List;

@RestController
@RequestMapping("/api/viagens")
public class TravelController {

    private final TravelAggregatorService service;

    public TravelController(RestClient.Builder builder, TravelAggregatorService service) {
        this.service = service;
    }

    @GetMapping("/buscar")
    public List<String> buscar() {
        return service.buscarViagensSincrono();
    }
}