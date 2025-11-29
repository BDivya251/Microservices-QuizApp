package com.practise1.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.practise1.model.QuestionWrapper;
import com.practise1.model.Response;

@FeignClient("QUESTION-SERVICE")
public interface QuizInterface {
	@GetMapping("question/generate")
	public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam("categoryName") String categoryName,@RequestParam("numQ") Integer numQ);
	@PostMapping("question/getQuestions")
	public List<QuestionWrapper> getQuestionsFromId(@RequestBody List<Integer> id);
	@PostMapping("question/getScore")
	public ResponseEntity<Integer> getscore(@RequestBody List<Response> responses);
}
