package org.syamak.quizproject.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.syamak.quizproject.model.Questions;
import org.syamak.quizproject.service.QuestionService;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @GetMapping("allQuestions")
    public ResponseEntity<List<Questions>> getAllQuestions() {

       return questionService.getAllQuestions();
    }
    @GetMapping("category/{category}")
    public List<Questions> getAllQuestionsByCategory(@PathVariable String category) {
        return questionService.getQuestionsByCategory(category).getBody();
    }
    @PostMapping("add")
    public ResponseEntity<String> addQuestion(@RequestBody Questions questions) {
        return questionService.addQuestion(questions);
    }
}
