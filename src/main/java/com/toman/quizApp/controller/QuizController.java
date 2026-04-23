package com.toman.quizApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.toman.quizApp.model.QuestionWrapper;
import com.toman.quizApp.model.Questions;
import com.toman.quizApp.model.UserAnswers;
import com.toman.quizApp.service.QuizService;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    @GetMapping("questions")
    public ResponseEntity<List<Questions>> getAllQuestions(){
        return quizService.getAllQuestions();
    }

    @GetMapping("question/{id}")
    public ResponseEntity<Questions> getQuestionByID(@PathVariable Integer id){
        return quizService.getQuestionByID(id);
    }

    @PostMapping("newsubquestion")
    public ResponseEntity<String> createNewQuestions(@RequestParam String subject, Integer limit, String title){
        
        return quizService.createNewQuestions(subject,limit,title);
    }

    @PostMapping("newquestion")
    public ResponseEntity<String> addNewQuestions(@RequestBody List<Questions> questions){
        return quizService.addNewQuestions(questions);
    }

    @GetMapping("quizquestion/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestionsByID(@PathVariable Integer id) {

        return quizService.getQuizQuestionsByID(id);
    }
    
    @GetMapping("answers/{id}")
    public ResponseEntity<String> checkAnswers(@PathVariable Integer id,@RequestBody List<UserAnswers> usrAns) {

        return quizService.checkAnswers(id,usrAns);
        
        
    }
    


    
}
