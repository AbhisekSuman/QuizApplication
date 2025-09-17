package com.kodnest.quizApp.services;

import com.kodnest.quizApp.dao.QuestionDao;
import com.kodnest.quizApp.entities.Questions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionDao dao;

    public List<Questions> getQuestion() {
        try {
            return dao.findAll();
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }
}
