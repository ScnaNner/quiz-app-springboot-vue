package com.example.quiz.dto;

import java.util.Map;

public class QuizResultDTO {
    private int score;
    private int total;
    private Map<Long, Integer> correctAnswers; // questionId -> correctAnswerIndex

    public QuizResultDTO(int score, int total, Map<Long, Integer> correctAnswers) {
        this.score = score;
        this.total = total;
        this.correctAnswers = correctAnswers;
    }

    public int getScore() { return score; }
    public int getTotal() { return total; }
    public Map<Long, Integer> getCorrectAnswers() { return correctAnswers; }
}
