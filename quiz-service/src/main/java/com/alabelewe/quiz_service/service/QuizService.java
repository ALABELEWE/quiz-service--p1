package com.alabelewe.quiz_service.service;


import com.alabelewe.quiz_service.dto.QuestionDTO;
import com.alabelewe.quiz_service.dto.Response;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface QuizService {
    ResponseEntity<String> createQuiz(String category, int numQ, String title);

    ResponseEntity<List<QuestionDTO>> getQuizQuestion(int id);


    ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses);
}
