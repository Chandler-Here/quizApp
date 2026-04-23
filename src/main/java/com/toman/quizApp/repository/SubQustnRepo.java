package com.toman.quizApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.toman.quizApp.model.SubQuestions;

@Repository
public interface SubQustnRepo extends JpaRepository<SubQuestions, Integer>{
    
}
