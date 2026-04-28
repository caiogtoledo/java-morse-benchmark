# Plano: Morse Code Benchmark

## 1. Visão Geral
Projeto simples que compara a decodificação de código Morse entre:
- **Java nativo**: implementação manual em Java
- **LLM**: chamada ao Gemini via LangChain4j

## 2. Funcionalidades

### 2.1 Morse Decoder (Java nativo)
- Recebe string em código Morse (ex: `.- -... -.-.`)
- Retorna texto decodificado
- Usa mapa estático de símbolos

### 2.2 LLM Morse Decoder (Gemini)
- Envia string em Morse para o Gemini via LangChain4j
- Recebe texto decodificado de volta
- Mede tempo de resposta da API

### 2.3 Benchmark
- Gera N frases aleatórias em Morse
- Para cada frase, executa ambas as decodificações
- Coleta: tempo de execução, acerto/erro
- Gera relatório consolidado

## 3. Stack
- **Java 17+** (puro, sem framework)
- **LangChain4j** + module Gemini
- **Java records** para DTOs
- Execução via terminal (sem servidor HTTP)

## 4. Estrutura de Arquivos
```
src/main/java/com/benchmark/
├── MorseDecoder.java          # lógica Java pura
├── LlmMorseDecoder.java      # cliente Gemini
├── BenchmarkRunner.java       # runner do benchmark
├── dto/
│   └── BenchmarkResult.java   # resultado consolidado
└── Main.java                 # entrada da aplicação
```

src/main/resources/
├── application.properties    # config da API Gemini (opcional)
```

## 5. Execução
- `java Main.java` — executa benchmark via terminal
- Sem necessidade de servidor HTTP

## 7. Métricas de Saída
- Tempo médio de execução (ms)
- Taxa de acerto (%)
- Comparação lado a lado por frase