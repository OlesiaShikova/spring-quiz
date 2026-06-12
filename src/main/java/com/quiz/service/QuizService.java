package com.quiz.service;

import com.quiz.model.Question;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.ObjectMapper;


import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
public class QuizService {
    @Value("${groq.api.key}")
    private String apiKey;

    @Value("${groq.api.url}")
    private String apiUrl;

    @Value("${groq.model}")
    private String model;

    private RestClient restClient;
    private final ObjectMapper mapper = new ObjectMapper();

    public List<Question> generateQuestions(String difficulty, int count) {
        String diffText = switch (difficulty) {
            case "easy" -> "einfach (Grundlagen, Annotations, Basics)";
            case "medium" -> "mittel (Architektur, JPA, Testing)";
            case "hard" -> "schwer (AOP, Locking, Transaktionen, Internals)";
            default -> "gemischt (einfach, mittel und schwer)";
        };
        String promt = """
                Generire genau %d Interview-Fragen über Spring Boot auf Deutsch.
                Schwirigkeitsgrad: %s.
                Antworte NUR mit einm JSON-Array, kein Text davor oder danach.
                Jedes Objekt hat folgende Felder:
                - "id": fortlaufende Nummer als String
                - "difficulty": "%s"
                - "question": die Frage auf Deutsch
                - "answer": eine klare, präzise Antwort auf Deutsch (max 60 Wörter)
                """.formatted(count, diffText, difficulty.equals("all") ? "easy/medium/hard" : difficulty);

        Map<String, Object> requestBody = Map.of(
                "model", model, "max_tokens", 2000,
                "messages",
                List.of(
                        Map.of("role", "system", "content",
                                "Du bist ein Spring Boot Experte. Du generierst ausschließlich Fragen über Spring Boot " +
                                        "und Java. Antworte immer nur mit validem JSON."),
                        Map.of("role", "user", "content", promt)
                )
        );
        try {
            String responseBody = RestClient.create()
                    .post()
                    .uri(apiUrl)
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .body(requestBody)
                    .retrieve()
                    .body(String.class);
            String content = mapper.readTree(responseBody)
                    .at("/choices/0/message/content").asText();

            int start = content.indexOf('[');
            int end = content.lastIndexOf(']') + 1;
            String json = content.substring(start, end);

            Question[] questions = mapper.readValue(json, Question[].class);
            return Arrays.asList(questions);

        } catch (Exception e) {
            e.printStackTrace();
            return List.of(new Question("err", difficulty,
                    "Fehler beim Generieren",
                    "Fehler: " + e.getMessage()));
        }
    }

    public String explainDeeper(String questionText, String answer) {
        String prompt = """
                Du bist ein freundlicher Spring Boot Experte.
                Erkläre die folgende Frage tiefer auf Deutsch mit einem konkreten Code-Beispiel.
                Halte die Antwort kurz und präzise (max 150 Wörter).
                
                Frage: %s
                Basis-Antwort: %s
                """.formatted(questionText, answer);

        Map<String, Object> requestBody = Map.of(
                "model", model,
                "max_tokens", 400,
                "messages", List.of(
                        Map.of("role", "system", "content",
                                "Du bist ein Spring Boot Experte. Antworte nur auf Spring Boot Fragen."),
                        Map.of("role", "user", "content", prompt)
                )
        );

        try {
            String responseBody = RestClient.create()
                    .post()
                    .uri(apiUrl)
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .body(requestBody)
                    .retrieve()
                    .body(String.class);

            return mapper.readTree(responseBody)
                    .at("/choices/0/message/content").asText();

        } catch (Exception e) {
            return "Fehler: " + e.getMessage();
        }

    }
}
