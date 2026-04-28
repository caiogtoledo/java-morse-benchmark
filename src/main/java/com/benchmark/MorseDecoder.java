package com.benchmark;

import java.util.HashMap;
import java.util.Map;

public class MorseDecoder {

    private static final Map<String, Character> MORSE_TO_CHAR = new HashMap<>();
    private static final Map<Character, String> CHAR_TO_MORSE = new HashMap<>();

    static {
        MORSE_TO_CHAR.put(".-", 'A');    MORSE_TO_CHAR.put("-...", 'B');  MORSE_TO_CHAR.put("-.-.", 'C');
        MORSE_TO_CHAR.put("-..", 'D');   MORSE_TO_CHAR.put(".", 'E');      MORSE_TO_CHAR.put("..-.", 'F');
        MORSE_TO_CHAR.put("--.", 'G');   MORSE_TO_CHAR.put("....", 'H');  MORSE_TO_CHAR.put("..", 'I');
        MORSE_TO_CHAR.put(".---", 'J');   MORSE_TO_CHAR.put("-.-", 'K');   MORSE_TO_CHAR.put(".-..", 'L');
        MORSE_TO_CHAR.put("--", 'M');   MORSE_TO_CHAR.put("-.", 'N');   MORSE_TO_CHAR.put("---", 'O');
        MORSE_TO_CHAR.put(".--.", 'P');  MORSE_TO_CHAR.put("--.-", 'Q');  MORSE_TO_CHAR.put(".-.", 'R');
        MORSE_TO_CHAR.put("...", 'S');   MORSE_TO_CHAR.put("-", 'T');    MORSE_TO_CHAR.put("..-", 'U');
        MORSE_TO_CHAR.put("...-", 'V');  MORSE_TO_CHAR.put(".--", 'W');   MORSE_TO_CHAR.put("-..-", 'X');
        MORSE_TO_CHAR.put("-.--", 'Y'); MORSE_TO_CHAR.put("--..", 'Z');

        MORSE_TO_CHAR.put("-----", '0'); MORSE_TO_CHAR.put(".----", '1'); MORSE_TO_CHAR.put("..---", '2');
        MORSE_TO_CHAR.put("...--", '3'); MORSE_TO_CHAR.put("....-", '4'); MORSE_TO_CHAR.put(".....", '5');
        MORSE_TO_CHAR.put("-....", '6'); MORSE_TO_CHAR.put("--...", '7'); MORSE_TO_CHAR.put("---..", '8');
        MORSE_TO_CHAR.put("----.", '9');

        MORSE_TO_CHAR.put(".-.-.-", '.'); MORSE_TO_CHAR.put("--..--", ','); MORSE_TO_CHAR.put("..--..", '?');
        MORSE_TO_CHAR.put(".----.", '\''); MORSE_TO_CHAR.put("-.-.--", '!'); MORSE_TO_CHAR.put("-..-.", '/');
        MORSE_TO_CHAR.put("-.--.", '(');  MORSE_TO_CHAR.put("-.--.-", ')'); MORSE_TO_CHAR.put(".-...", '&');
        MORSE_TO_CHAR.put("---...", ':'); MORSE_TO_CHAR.put("-.-.-.", ';'); MORSE_TO_CHAR.put("..--.-", '_');
        MORSE_TO_CHAR.put(". .-.-", '"'); MORSE_TO_CHAR.put("-...-", '=');  MORSE_TO_CHAR.put(". -..", '`');

        MORSE_TO_CHAR.put("...-..-", '+'); MORSE_TO_CHAR.put("-....-", '-'); MORSE_TO_CHAR.put(".-.-.-", '.');
        MORSE_TO_CHAR.put("..--.-", '~');

        for (Map.Entry<String, Character> entry : MORSE_TO_CHAR.entrySet()) {
            CHAR_TO_MORSE.put(entry.getValue(), entry.getKey());
        }
    }

    public String decode(String morse) {
        if (morse == null || morse.isBlank()) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        String[] words = morse.trim().split("\\s{7}");

        for (int i = 0; i < words.length; i++) {
            if (i > 0) {
                result.append(' ');
            }
            String[] letters = words[i].trim().split("\\s+");
            for (String letter : letters) {
                if (!letter.isBlank()) {
                    Character c = MORSE_TO_CHAR.get(letter.trim());
                    result.append(c != null ? c : '?');
                }
            }
        }
        return result.toString();
    }

    public String encode(String text) {
        if (text == null || text.isBlank()) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        String upper = text.toUpperCase();

        for (int i = 0; i < upper.length(); i++) {
            char c = upper.charAt(i);
            if (c == ' ') {
                result.append("       ");
            } else {
                String morse = CHAR_TO_MORSE.get(c);
                result.append(morse != null ? morse : "?");
                if (i < upper.length() - 1 && upper.charAt(i + 1) != ' ') {
                    result.append(' ');
                }
            }
        }
        return result.toString();
    }
}