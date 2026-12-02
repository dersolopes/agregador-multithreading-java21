package com.example.agregador_multithreading_java21.mock;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mock")
public class MockTravelProviderController {

    @GetMapping("/voos/parceiro-a")
    public String getVoosParceiroA() throws InterruptedException {
        // Simula uma demora de rede/processamento de 2 segundos
        Thread.sleep(2000);
        return "Voos do Parque A [Preço: R$ 850]";
    }

    @GetMapping("/voos/parceiro-b")
    public String getVoosParceiroB() throws InterruptedException {
        // Simula uma demora de 2.5 segundos
        Thread.sleep(2500);
        return "Voos do Parque B [Preço: R$ 790]";
    }

    @GetMapping("/hoteis/parceiro-c")
    public String getHoteisParceiroC() throws InterruptedException {
        // Simula uma demora de 3 segundos
        Thread.sleep(3000);
        return "Hotéis do Parque C [Preço: R$ 1200]";
    }
}