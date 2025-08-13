package com.alabelewe.quiz_service.dto;


import lombok.Data;

@Data
public class QuizDTO {

    private String categoryName;
    private Integer numQuestions;
    private String title;
}
