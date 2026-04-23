package com.toman.quizApp.service;


import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.toman.quizApp.exceptions.ResourceNotFoundException;
import com.toman.quizApp.model.QuestionWrapper;
import com.toman.quizApp.model.Questions;
import com.toman.quizApp.model.SubQuestions;
import com.toman.quizApp.model.UserAnswers;
import com.toman.quizApp.repository.QuestionsRepo;
import com.toman.quizApp.repository.SubQustnRepo;

@Service
public class QuizService {

    @Autowired
    QuestionsRepo   questionsRepo;

    @Autowired
    SubQustnRepo    subRepo;

    public ResponseEntity<List<Questions>> getAllQuestions() {

        List<Questions> questions = questionsRepo.findAll();

        return new ResponseEntity<>(questions,HttpStatus.OK);
    }

    public ResponseEntity<Questions> getQuestionByID(Integer id) {
        Questions question = questionsRepo.findById(id).orElseThrow(() -> 
                                    new ResourceNotFoundException("Requested Question not Found in DB"));

        return new ResponseEntity<>(question,HttpStatus.OK);
    }

    public ResponseEntity<String> createNewQuestions(String subject, Integer limit, String title) {

        List<Questions> subList = questionsRepo.findRandomQuestionsByCategory(subject,limit)
                                    .orElseThrow(() -> new ResourceNotFoundException
                        ("The mentioned List is not available in the DB"));


        SubQuestions subqstns = new SubQuestions();

        subqstns.setTitle(title);
        subqstns.setQuizQuestions(subList);

        subRepo.save(subqstns);

        return new ResponseEntity<>("Created Succesfully",HttpStatus.CREATED);
        
    }

    public ResponseEntity<String> addNewQuestions(List<Questions> questions) {
        questionsRepo.saveAll(questions);

        return new ResponseEntity<>("Added New Questions Succesfully",HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestionsByID(Integer id) {
        
        SubQuestions quizQuestions = subRepo.findById(id)
                                    .orElseThrow(() -> new ResourceNotFoundException("Not Found"));

        List<Questions> quesFromDB = quizQuestions.getQuizQuestions();
        List<QuestionWrapper> quesForUser = new ArrayList<>();

        for(Questions q : quesFromDB){
            QuestionWrapper qw = new QuestionWrapper(q.getId(), q.getQuestion(), q.getOptionA(), q.getOptionB(),q.getOptionC(), q.getOptionD());
            quesForUser.add(qw);
        }

        return new ResponseEntity<>(quesForUser,HttpStatus.OK);

    }

    public ResponseEntity<String> checkAnswers(Integer id, List<UserAnswers> usrAns) {
        SubQuestions quizQuestions = subRepo.findById(id)
                                    .orElseThrow(() -> new ResourceNotFoundException("Not Found"));

        List<Questions> quesFromDB = quizQuestions.getQuizQuestions();

        int i=0;
        int count=0;
        for(Questions q: quesFromDB){
            if(usrAns.get(i).getAnswer().equals(q.getRightAnswer())){
                count++;
            }
            i++;
        }

        return new ResponseEntity<>("Right Answers"+count,HttpStatus.OK);  

    }


}
