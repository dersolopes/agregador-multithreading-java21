# 🚀 Agregador de Viagens: Multithreading em Java 21 & Spring Boot 4.1.1

Projeto prático desenvolvido com fins didáticos para demonstrar a evolução do processamento concorrente e assíncrono em aplicações Java focadas em I/O Bound (chamadas de APIs HTTP externas).

O projeto simula um **Agregador de Buscas de Viagens** que precisa consultar 3 parceiros distintos (Companhia Aérea A, Companhia Aérea B e Rede Hoteleira C) com latências simuladas entre 2.0s e 3.0s para consolidar os resultados de busca para o usuário.

---

## 🛠️ Tecnologias Utilizadas

* **Java 21**
* **Spring Boot 4.1.1**
* **Spring Web (`RestClient`)**
* **Maven**

---

## 🗺️ Roteiro do Aprendizado (Evolução Concorrente)

* [x] **Etapa 1: Modelo Síncrono Tradicional** — Execução sequencial bloqueante (~7.5s de latência total).
* [ ] **Etapa 2: Concorrência Clássica (`@Async` + `CompletableFuture`)** — Paralelização utilizando Pools de Threads (`ThreadPoolTaskExecutor`).
* [ ] **Etapa 3: A Revolução do Java 21 (Virtual Threads)** — Concorrência leve via Project Loom (`Executors.newVirtualThreadPerTaskExecutor`).
* [ ] **Etapa 4: Resiliência e Tratamento de Erros** — Tolerância a falhas, timeouts e prevenção contra *Thread Pinning*.

---

## 🚀 Como Executar o Projeto

### Pré-requisitos
* Java 21 instalado
* Maven 3.9+ instalado

### Passos
1. Clone o repositório:
   ```bash
   git clone [https://github.com/SEU-USUARIO/agregador-multithreading-java21.git](https://github.com/SEU-USUARIO/agregador-multithreading-java21.git)
   cd agregador-multithreading-java21