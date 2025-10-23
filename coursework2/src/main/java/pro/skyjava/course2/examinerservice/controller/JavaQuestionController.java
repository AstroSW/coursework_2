package pro.skyjava.course2.examinerservice.controller;

import org.springframework.web.bind.annotation.*;
import pro.skyjava.course2.examinerservice.domain.Question;
import pro.skyjava.course2.examinerservice.service.JavaQuestionService;

import java.util.*;

@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {

    private final JavaQuestionService questionService;

    public JavaQuestionController(JavaQuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping("/add")
    public String addQuestion(
            @RequestParam("question") String question,
            @RequestParam("answer") String answer) {

        return questionService.addQuestion(question, answer);
    }

    @GetMapping("/remove")
    public String removeQuestion(
            @RequestParam("question") String question,
            @RequestParam("answer") String answer) {

        return questionService.removeQuestion(question, answer);
    }

    @GetMapping("/find")
    public Set<Question> getAllQuestions() {
        return questionService.getAllQuestions();
    }
}