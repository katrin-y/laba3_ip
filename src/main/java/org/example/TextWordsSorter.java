package org.example;

import java.util.*;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public class TextWordsSorter {
    private static final String DELIMITERS_REGEX = "[\\s,.]+";
    private Pattern delimitersPattern;

    public TextWordsSorter() {
        try {
            this.delimitersPattern = Pattern.compile(DELIMITERS_REGEX);
        } catch (PatternSyntaxException e) {
            throw new IllegalStateException("Invalid delimiter pattern", e);
        }
    }

    public List<String> splitIntoWords(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Input text cannot be null");
        }

        List<String> words = new ArrayList<>();
        try {
            String[] parts = text.split(delimitersPattern.pattern());
            for (String part : parts) {
                if (!part.trim().isEmpty()) {
                    words.add(part.trim());
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error splitting text into words", e);
        }
        return words;
    }

    public List<String> filterLatinWords(List<String> words) {
        if (words == null) {
            throw new IllegalArgumentException("Words list cannot be null");
        }

        List<String> latinWords = new ArrayList<>();
        for (String word : words) {
            if (isValidLatinWord(word)) {
                latinWords.add(word);
            }
        }
        return latinWords;
    }

    private boolean isValidLatinWord(String word) {
        if (word == null || word.isEmpty()) {
            return false;
        }
        return word.matches("[a-zA-Z]+");
    }

    public List<String> sortWords(List<String> words) {
        if (words == null) {
            throw new IllegalArgumentException("Words list cannot be null");
        }

        try {
            List<String> sortedWords = new ArrayList<>(words);
            sortedWords.sort(String.CASE_INSENSITIVE_ORDER);
            return sortedWords;
        } catch (Exception e) {
            throw new RuntimeException("Error sorting words", e);
        }
    }

    public List<String> processText(List<String> textLines) {
        if (textLines == null) {
            throw new IllegalArgumentException("Text lines cannot be null");
        }

        try {
            List<String> allWords = new ArrayList<>();

            for (String line : textLines) {
                if (line != null && !line.trim().isEmpty()) {
                    List<String> wordsFromLine = splitIntoWords(line);
                    List<String> latinWords = filterLatinWords(wordsFromLine);
                    allWords.addAll(latinWords);
                }
            }

            return sortWords(allWords);

        } catch (Exception e) {
            throw new RuntimeException("Error processing text", e);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TextWordsSorter processor = new TextWordsSorter();

        System.out.println("Введите текст (для завершения ввода введите пустую строку):");

        try {
            List<String> textLines = new ArrayList<>();

            while (true) {
                String line = scanner.nextLine();
                if (line == null || line.trim().isEmpty()) {
                    break;
                }
                textLines.add(line);
            }

            List<String> sortedWords = processor.processText(textLines);

            System.out.println("\nСлова в порядке латинского алфавита:");
            for (String word : sortedWords) {
                System.out.println(word);
            }

        } catch (Exception e) {
            System.err.println("Ошибка при обработке текста: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                scanner.close();
            } catch (Exception e) {
                System.err.println("Ошибка при закрытии сканера: " + e.getMessage());
            }
        }
    }
}