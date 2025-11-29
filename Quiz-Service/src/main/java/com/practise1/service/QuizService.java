package com.practise1.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.practise1.feign.QuizInterface;
import com.practise1.model.QuestionWrapper;
import com.practise1.model.Quiz;
import com.practise1.model.Response;
import com.practise1.repository.QuizRepository;

@Service
public class QuizService{
	@Autowired
	public QuizRepository quizRepository;
	@Autowired
	public QuizInterface quizInterface;

	public ResponseEntity<String> createQuiz(String category, Integer numQuestions, String title) {
		// TODO Auto-generated method stub
		List<Integer> questions = quizInterface.getQuestionsForQuiz(category,numQuestions).getBody();
		Quiz quiz = new Quiz();
		quiz.setTitle(title);
		quiz.setQuestions(questions);
		quizRepository.save(quiz);
		return new ResponseEntity<>("Successs",HttpStatus.CREATED);
	}
	@CircuitBreaker(name = "question-service", fallbackMethod = "questionServiceFallback")

	public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(Integer id){
		Quiz quiz=quizRepository.findById(id).get();
		List<Integer> questionsIds=quiz.getQuestions();
		List<QuestionWrapper> questionForUser = new ArrayList<>();
		List<QuestionWrapper> questions= quizInterface.getQuestionsFromId(questionsIds);
		return ResponseEntity.ok(questions);
	}
	
	@CircuitBreaker(name = "question-service", fallbackMethod = "scoreFallback")
	public ResponseEntity<Integer> calculateResult(Integer id,List<Response> response){
		ResponseEntity<Integer> score = quizInterface.getscore(response);
		return score;
	}
	public ResponseEntity<List<QuestionWrapper>> questionServiceFallback(List<Integer> ids, Throwable ex) {
	    System.out.println("QUESTION-SERVICE is down. Fallback executed.");
	    return ResponseEntity.ok(Collections.emptyList()); // or default response
	}
	public ResponseEntity<Integer> scoreFallback(Integer id, List<Response> response, Throwable ex) {
	    System.out.println(" CIRCUIT BREAKER for calculating score — fallback called");
	    return ResponseEntity.ok(0);
	}


	
}
