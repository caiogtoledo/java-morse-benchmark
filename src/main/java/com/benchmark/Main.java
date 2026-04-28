package com.benchmark;

import com.benchmark.dto.BenchmarkResult;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class Main {

    private static final Path ENV_FILE = Paths.get(".env");

    private static String loadApiKey() {
        String apiKey = System.getenv("GEMINI_API_KEY");
        if (apiKey != null && !apiKey.isBlank()) {
            return apiKey;
        }

        if (Files.exists(ENV_FILE)) {
            try {
                List<String> lines = Files.readAllLines(ENV_FILE);
                for (String line : lines) {
                    line = line.trim();
                    if (line.startsWith("GEMINI_API_KEY=")) {
                        String value = line.substring("GEMINI_API_KEY=".length()).trim();
                        if (!value.isEmpty() && !value.startsWith("#")) {
                            return value;
                        }
                    }
                }
            } catch (IOException e) {
                System.err.println("Aviso: erro ao ler .env: " + e.getMessage());
            }
        }

        return null;
    }

    private static final String[] SAMPLE_PHRASES = {
        "HELLO WORLD",
        "SOS",
        "THIS IS A TEST",
        "MORSE CODE BENCHMARK",
        "QUICK BROWN FOX",
        "THE QUICK BROWN FOX JUMPS OVER THE LAZY DOG",
        "JAVA IS GREAT",
        "AI VS NATIVE CODE",
        "HELLO AI",
        "CODING IS FUN"
    };

    public static void main(String[] args) {
        String apiKey = loadApiKey();
        if (apiKey == null || apiKey.isBlank()) {
            System.err.println("ERRO: GEMINI_API_KEY não configurada!");
            System.err.println("Crie um arquivo .env com: GEMINI_API_KEY=sua_chave_aqui");
            System.err.println("Ou defina a variável de ambiente: export GEMINI_API_KEY=sua_chave_aqui");
            System.exit(1);
        }

        MorseDecoder javaDecoder = new MorseDecoder();
        LlmMorseDecoder llmDecoder = new LlmMorseDecoder(apiKey);

        System.out.println("=== Morse Code Benchmark ===\n");

        List<BenchmarkResult> results = new ArrayList<>();

        for (String phrase : SAMPLE_PHRASES) {
            String morse = javaDecoder.encode(phrase);
            System.out.println("Frases: " + phrase);
            System.out.println("Morse: " + morse);

            long startJava = System.nanoTime();
            String javaResult = javaDecoder.decode(morse);
            long javaTime = System.nanoTime() - startJava;

            long startLlm = System.nanoTime();
            String llmResult = llmDecoder.decode(morse);
            long llmTime = System.nanoTime() - startLlm;

            BenchmarkResult result = BenchmarkResult.create(morse, phrase, javaResult, llmResult, javaTime, llmTime);
            results.add(result);

            System.out.printf("  Java: %s (%.3f ms) %s%n", javaResult, javaTime / 1_000_000.0, result.javaCorrect() ? "[OK]" : "[ERRO]");
            System.out.printf("  LLM:  %s (%.3f ms) %s%n", llmResult, llmTime / 1_000_000.0, result.llmCorrect() ? "[OK]" : "[ERRO]");
            System.out.println();
        }

        printSummary(results);
    }

    private static void printSummary(List<BenchmarkResult> results) {
        long totalJavaTime = results.stream().mapToLong(BenchmarkResult::javaTimeNanos).sum();
        long totalLlmTime = results.stream().mapToLong(BenchmarkResult::llmTimeNanos).sum();
        long javaCorrect = results.stream().filter(BenchmarkResult::javaCorrect).count();
        long llmCorrect = results.stream().filter(BenchmarkResult::llmCorrect).count();

        System.out.println("=== RESUMO ===");
        System.out.printf("Total Java Time: %.3f ms%n", totalJavaTime / 1_000_000.0);
        System.out.printf("Total LLM Time:  %.3f ms%n", totalLlmTime / 1_000_000.0);
        System.out.printf("Java Accuracy:  %d/%d (%.1f%%)%n", javaCorrect, results.size(), (javaCorrect * 100.0) / results.size());
        System.out.printf("LLM Accuracy:   %d/%d (%.1f%%)%n", llmCorrect, results.size(), (llmCorrect * 100.0) / results.size());
        System.out.printf("Speedup Java/LLM: %.2fx%n", (double) totalLlmTime / totalJavaTime);
    }
}