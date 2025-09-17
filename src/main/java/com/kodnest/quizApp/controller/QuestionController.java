package com.kodnest.quizApp.controller;

import com.kodnest.quizApp.entities.Questions;
import com.kodnest.quizApp.services.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/api/question")
public class QuestionController {

    @Autowired
    private QuestionService service;

    @GetMapping("/getQuestion")
    @ResponseBody
    public ResponseEntity<?> getQuestion(){
          try {
              List<Questions> questions = service.getQuestion();
              return ResponseEntity.ok(Map.of("questions",questions));
          } catch (Exception e) {
              e.printStackTrace();
              return ResponseEntity.badRequest().body(Map.of("Error", e.getMessage()));
          }
    }
}
