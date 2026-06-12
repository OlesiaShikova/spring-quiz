package com.quiz.controller;

import com.quiz.model.Question;
import com.quiz.service.QuizService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
public class QuizController {
    private final QuizService quizService;
    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @GetMapping("/")
    public String index() {return "index";}

    @GetMapping("/questions")
    @ResponseBody
    public List<Question> getQuestions(
            @RequestParam(defaultValue = "all") String difficulty,
            @RequestParam(defaultValue = "5") int count) {
        return quizService.generateQuestions(difficulty, count);
    }

    @PostMapping("/explain")
    @ResponseBody
    public Map<String, String> explain(@RequestBody Map<String, String> payload) {
        String explanation = quizService.explainDeeper(
                payload.get("question"),
                payload.get("answer")
        );
        return Map.of("explanation", explanation);
    }

}
