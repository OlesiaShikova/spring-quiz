# Spring Boot Quiz – KI-generiertes Interview-Quiz

Eine interaktive Web-Anwendung, die per Knopfdruck Spring-Boot-Interviewfragen in
unterschiedlichen Schwierigkeitsgraden generiert (leicht/mittel/schwer), im Chat-Stil
anzeigt und auf Wunsch mit einer vertieften KI-Erklärung samt Code-Beispiel ergänzt.

## Features

- Dynamische Generierung von Interviewfragen zu Spring Boot über ein LLM (Groq API)
- Auswahl des Schwierigkeitsgrads (leicht, mittel, schwer, gemischt)
- Anzeige der Antworten im Chat-Bubble-Design
- „Tiefer erklären“-Funktion mit KI-generiertem Code-Beispiel pro Frage

## Tech-Stack

| Bereich | Technologie |
|---|---|
| Sprache | Java 17 |
| Framework | Spring Boot 4 (Web MVC, Thymeleaf) |
| Frontend | Thymeleaf-Template, Bootstrap 5, Vanilla JS |
| KI-Anbindung | Groq API über `RestClient` |
| Build | Maven |

## Projektstruktur

```
src/main/java/com/quiz/
├── SpringQuizApplication.java   # Spring Boot Entry Point
├── model/Question.java          # Datenmodell für eine Quizfrage
├── controller/QuizController.java  # Web- und REST-Endpunkte
└── service/QuizService.java     # Anbindung an die Groq-API (Fragen generieren, erklären)

src/main/resources/templates/
└── index.html                   # Chat-artige Oberfläche
```

## API-Endpunkte

| Methode | Endpunkt | Beschreibung |
|---|---|---|
| `GET`  | `/` | Quiz-Oberfläche |
| `GET`  | `/questions?difficulty=&count=` | Neue Fragen generieren lassen |
| `POST` | `/explain` | Vertiefte Erklärung zu einer Frage anfordern |

## Setup & Ausführen

1. Repository klonen
2. Umgebungsvariablen für die Groq-API setzen:
   ```bash
   export GROQ_API_KEY=dein_api_key
   export GROQ_API_URL=https://api.groq.com/openai/v1/chat/completions
   export GROQ_MODEL=llama-3.3-70b-versatile
   ```
3. Anwendung starten:
   ```bash
   ./mvnw spring-boot:run
   ```
4. Im Browser öffnen: `http://localhost:8080`

## Status

Lernprojekt zur Kombination von Spring Boot, Thymeleaf-Frontends und LLM-Integration.
