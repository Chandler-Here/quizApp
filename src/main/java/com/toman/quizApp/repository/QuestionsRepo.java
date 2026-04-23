package com.toman.quizApp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.toman.quizApp.model.Questions;

@Repository
public interface QuestionsRepo extends JpaRepository<Questions,Integer>{

    @Query(value = "SELECT * FROM questions WHERE subject = :subject ORDER BY RANDOM() LIMIT :limit", nativeQuery = true)
    Optional<List<Questions>> findRandomQuestionsByCategory(@Param("subject") String subject,
                                              @Param("limit") int limit);
    
}
