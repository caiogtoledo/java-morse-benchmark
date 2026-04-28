package com.benchmark.dto;

public record BenchmarkResult(
    String morseCode,
    String expectedText,
    String javaResult,
    String llmResult,
    boolean javaCorrect,
    boolean llmCorrect,
    long javaTimeNanos,
    long llmTimeNanos
) {
    public static BenchmarkResult create(
            String morseCode,
            String expectedText,
            String javaResult,
            String llmResult,
            long javaTimeNanos,
            long llmTimeNanos) {
        boolean javaCorrect = expectedText.equalsIgnoreCase(javaResult);
        boolean llmCorrect = expectedText.equalsIgnoreCase(llmResult);
        return new BenchmarkResult(
                morseCode, expectedText, javaResult, llmResult,
                javaCorrect, llmCorrect, javaTimeNanos, llmTimeNanos);
    }
}