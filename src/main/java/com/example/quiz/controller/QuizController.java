package com.example.quiz.controller;

import com.example.quiz.dto.QuestionDTO;
import com.example.quiz.dto.QuizResultDTO;
import com.example.quiz.dto.UserAnswerDTO;
import com.example.quiz.model.Question;
import com.example.quiz.service.QuizService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.CrossOrigin; // <-- ADD THIS IMPORT

import java.util.List;

@RestController
@RequestMapping("/api/quiz")
@CrossOrigin(origins = "*") // <-- ALLOW FRONTEND TO CONNECT TO BACKEND
public class QuizController {

    private final QuizService service;

    public QuizController(QuizService service) {
        this.service = service;
    }

    // POST /api/quiz/questions (Create question)
    @PostMapping("/questions")
    public Question addQuestion(@Valid @RequestBody Question question) {
        return service.createQuestion(question);
    }

    // GET /api/quiz/questions (Get questions without correct answers)
    @GetMapping("/questions")
    public List<QuestionDTO> getQuestions() {
        return service.getAllQuestions();
    }

    // POST /api/quiz/submit (Submit user answers)
    //@PostMapping("/submit")
    //public String submitAnswers(@RequestBody List<UserAnswerDTO> answers) {
    //    return service.evaluateQuiz(answers);
    //}

    // DELETE /api/quiz/questions/{id} (Delete question)
    @DeleteMapping("/questions/{id}")
    public ResponseEntity<String> deleteQuestion(@PathVariable long id) {
        boolean deleted = service.deleteQuestion(id);
        if(deleted){
            return ResponseEntity.ok("Question deleted successfully with id: " + id);
        }else{
            return ResponseEntity.status(404).body("Question not found with id: " + id);
        }
    }

    // Put /api/quiz/questions/{id} (Update question)
    @PutMapping("/questions/{id}")
    public ResponseEntity<Question> updateQuestion(@PathVariable long id, @Valid @RequestBody Question updatedQuestion) {
        try{
            Question question = service.updateQuestion(id,updatedQuestion);
            return ResponseEntity.ok(question);
        }catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }

    }

    @PostMapping("/submit")
    public ResponseEntity<QuizResultDTO> submitAnswers(@RequestBody List<UserAnswerDTO> answers) {
        QuizResultDTO result = service.evaluateQuizDetailed(answers);
        return ResponseEntity.ok(result);
    }

}
