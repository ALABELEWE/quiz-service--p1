package com.alabelewe.quiz_service.service;



import com.alabelewe.quiz_service.dto.QuestionDTO;
import com.alabelewe.quiz_service.dto.Response;
import com.alabelewe.quiz_service.feign.QuizInterface;
import com.alabelewe.quiz_service.model.Quiz;
import com.alabelewe.quiz_service.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
public class QuizServiceImpl implements QuizService {

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    QuizInterface quizInterface;



    @Override
    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {

        List<Integer> questions = quizInterface.getQuestionsForQuiz(category, numQ).getBody();
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questions);
        quizRepository.save(quiz);

        return new ResponseEntity<>("Success", HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<QuestionDTO>> getQuizQuestion(int id) {
        Quiz quiz = quizRepository.findById(id).get();
        List<Integer> questionIds = quiz.getQuestionIds();
        ResponseEntity<List<QuestionDTO>> questions = quizInterface.getQuestionsForQuiz(questionIds);
        return questions;
    }

    @Override
    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {

        ResponseEntity<Integer> score = quizInterface.getScore(responses);

        return score;
    }

}
