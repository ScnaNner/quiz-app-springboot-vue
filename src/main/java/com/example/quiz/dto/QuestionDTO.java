package com.example.quiz.dto;

import java.util.List;

public class QuestionDTO {
    private Long id;
    private String prompt;
    private List<String> options;

    public QuestionDTO(Long id, String prompt, List<String> options) {
        this.id = id;
        this.prompt = prompt;
        this.options = options;
    }

    public Long getId() { return id; }
    public String getPrompt() { return prompt; }
    public List<String> getOptions() { return options; }
}