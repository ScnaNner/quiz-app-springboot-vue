package com.example.quiz.dto;

public class UserAnswerDTO {
    private Long questionId;
    private int selectedOptionIndex;

    public UserAnswerDTO() {}

    public Long getQuestionId() { return questionId; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }

    public int getSelectedOptionIndex() { return selectedOptionIndex; }
    public void setSelectedOptionIndex(int selectedOptionIndex) { this.selectedOptionIndex = selectedOptionIndex; }
}
