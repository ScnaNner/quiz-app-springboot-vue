package com.example.quiz.service;

import com.example.quiz.dto.QuestionDTO;
import com.example.quiz.dto.QuizResultDTO;
import com.example.quiz.dto.UserAnswerDTO;
import com.example.quiz.model.Question;
import com.example.quiz.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class QuizService {

    private final QuestionRepository repository;

    @Autowired
    public QuizService(QuestionRepository repository) {
        this.repository = repository;
    }

    // Add a new question to MySQL
    public Question createQuestion(Question question) {
        return repository.save(question);
    }

    // Retrieve all questions converted to DTOs (correct answers hidden)
    public List<QuestionDTO> getAllQuestions() {
        List<Question> questions = repository.findAll();
        List<QuestionDTO> dtos = new ArrayList<>();
        for (Question q : questions) {
            dtos.add(new QuestionDTO(q.getId(), q.getPrompt(), q.getOptions()));
        }
        return dtos;
    }

    // Evaluate user submissions and calculate score
    public String evaluateQuiz(List<UserAnswerDTO> userAnswers) {
        int score = 0;
        int total = userAnswers.size();

        for (UserAnswerDTO answer : userAnswers) {
            Question question = repository.findById(answer.getQuestionId()).orElse(null);
            if (question != null && question.getCorrectAnswerIndex() == answer.getSelectedOptionIndex()) {
                score++;
            }
        }

        return "Your score: " + score + " / " + total;
    }


    // Delete question
    public boolean deleteQuestion(Long id ){
        if (repository.existsById(id)){
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    // Update question
    public Question updateQuestion(Long id , Question updatedQuestion){
        return repository.findById(id).map(existingQuestion -> {
            existingQuestion.setPrompt(updatedQuestion.getPrompt());
            existingQuestion.setOptions(updatedQuestion.getOptions());
            existingQuestion.setCorrectAnswerIndex(updatedQuestion.getCorrectAnswerIndex());
            return repository.save(existingQuestion);
        }).orElseThrow(() -> new RuntimeException("Question not found with id: " + id));
    }

    public QuizResultDTO evaluateQuizDetailed(List<UserAnswerDTO> userAnswers) {
        int score = 0;
        int total = userAnswers.size();
        Map<Long, Integer> correctAnswersMap = new HashMap<>();

        for (UserAnswerDTO answer : userAnswers) {
            Question question = repository.findById(answer.getQuestionId()).orElse(null);
            if (question != null) {
                correctAnswersMap.put(question.getId(), question.getCorrectAnswerIndex());
                if (question.getCorrectAnswerIndex() == answer.getSelectedOptionIndex()) {
                    score++;
                }
            }
        }
        return new QuizResultDTO(score, total, correctAnswersMap);
    }

}