package com.example.agregador_multithreading_java21.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class TravelAggregatorService {

    private final RestClient restClient;

    public TravelAggregatorService(RestClient.Builder restClientBuilder) {
        // Apontando para o nosso próprio localhost na porta 8080
        this.restClient = restClientBuilder.baseUrl("http://localhost:8080/api/mock").build();
    }

    public List<String> buscarViagensSincrono() {
        long inicioTotal = System.currentTimeMillis();

        // 1. Busca parceiro A (bloqueia por ~2s)
        String resultadoA = restClient.get()
                .uri("/voos/parceiro-a")
                .retrieve()
                .body(String.class);

        // 2. Busca parceiro B (bloqueia por ~2.5s)
        String resultadoB = restClient.get()
                .uri("/voos/parceiro-b")
                .retrieve()
                .body(String.class);

        // 3. Busca parceiro C (bloqueia por ~3s)
        String resultadoC = restClient.get()
                .uri("/hoteis/parceiro-c")
                .retrieve()
                .body(String.class);

        long fimTotal = System.currentTimeMillis();
        System.out.println("Tempo total gasto (Síncrono): " + (fimTotal - inicioTotal) + " ms");

        return List.of(resultadoA, resultadoB, resultadoC);
    }
}