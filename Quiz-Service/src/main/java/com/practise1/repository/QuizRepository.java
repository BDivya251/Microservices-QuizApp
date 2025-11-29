package com.practise1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.practise1.model.Quiz;

@Repository
public interface QuizRepository extends JpaRepository<Quiz,Integer>{


}
