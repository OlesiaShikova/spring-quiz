package com.quiz.model;
import com.fasterxml.jackson.annotation.JacksonAnnotation;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Question {
    private String id;
    private String difficulty;
    private String question;
    private String answer;

    public Question() {
    }

    public Question(String id, String difficulty, String question, String answer) {
        this.id = id;
        this.difficulty = difficulty;
        this.question = question;
        this.answer = answer;
    }

    public String getId() {return id;}
    public String getDifficulty() {return difficulty;}
    public String getQuestion() {return question;}
    public String getAnswer() {return answer;}

    public void setId(String id) {this.id = id;}
    public void setDifficulty(String difficulty) {this.difficulty = difficulty;}
    public void setQuestion(String question) {this.question = question;}
    public void setAnswer(String answer) {this.answer = answer;}
}