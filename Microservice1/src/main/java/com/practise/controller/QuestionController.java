package com.practise.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.practise.model.Question;
import com.practise.model.QuestionWrapper;
import com.practise.model.Response;
import com.practise.service.*;

@RestController
@RequestMapping("/question")
public class QuestionController {
	@Autowired
	private QuestionService questionService;
	@Autowired
	Environment environment;
	@GetMapping("/allQuestions")
	public ResponseEntity<List<Question>> getAllQuestions() {
		return new ResponseEntity<>(questionService.getAllQuestions(), HttpStatus.OK);
	}
	
	
	@PostMapping("/")
	public Question postQuestion(@RequestBody Question que) {
		return questionService.addQues(que);
	}
	
	
	@GetMapping("category/{category}")
	public List<Question> getQuestionByCategory(@PathVariable String category){
		return questionService.getQuestionsByCateogory(category);
	}
	
	@GetMapping("/generate")
	public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam("categoryName") String categoryName,@RequestParam("numQ") Integer numQ) {
		return questionService.getQuestionsForQuiz(categoryName,numQ);
	}
	@PostMapping("getQuestions")
	public List<QuestionWrapper> getQuestionsFromId(@RequestBody List<Integer> id){
		System.out.println(environment.getProperty("local.server.port"));
		return questionService.getQuestionsFromId(id);
	}
	@PostMapping("getScore")
	public ResponseEntity<Integer> getscore(@RequestBody List<Response> responses){
		return questionService.getScore(responses);
	}
}
