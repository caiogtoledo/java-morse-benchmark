package com.benchmark;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;

public class LlmMorseDecoder {

    private final ChatModel model;

    public LlmMorseDecoder(String apiKey) {
        this.model = GoogleAiGeminiChatModel.builder()
                .apiKey(apiKey)
                .modelName("gemini-2.5-flash-lite")
                .build();
    }

    public String decode(String morse) {
        String prompt = """
                Decode the following Morse code into plain text.
                Return ONLY the decoded text, nothing else.

                Morse code: %s

                Decoded text:
                """.formatted(morse);

        String response = model.chat(prompt);
        return response.trim();
    }
}