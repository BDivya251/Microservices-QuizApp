package com.practise.service;

import java.awt.print.Pageable;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.practise.model.QuestionWrapper;
import com.practise.model.Response;
import com.practise.model.Question;
import com.practise.repository.QuestionRepository;

@Service
public class QuestionService {

	@Autowired
	private QuestionRepository questionRepository;
	public List<Question> getAllQuestions() {
		
		return questionRepository.findAll();
	}
	public Question addQues(Question que) {
		
		return questionRepository.save(que);
	}
	public List<Question> getQuestionsByCateogory(String category) {
		return questionRepository.findByCategory(category);
	
	}
	public ResponseEntity<List<Integer>> getQuestionsForQuiz(String categoryName,Integer numQ) {
//		Pageable pageable = PageRequest.of(0, numQ);
		List<Integer> questions = questionRepository.findRandomQuestionByCategory(categoryName, numQ);
		return new ResponseEntity<>(questions,HttpStatus.OK);
	}
	public List<QuestionWrapper> getQuestionsFromId(List<Integer> questionIds) {
//		// TODO Auto-generated method stub
//		return null;
		List<QuestionWrapper> wrappers = new ArrayList<>();
		List<Question> questions = new ArrayList<>();
		for(Integer id:questionIds) {
			questions.add(questionRepository.findById(id).get());
		}
		for(Question que:questions) {
			QuestionWrapper wrapper = new QuestionWrapper();
			wrapper.setId(que.getId());
			wrapper.setQuestionTitle(que.getQuestionTitle());
			wrapper.setOption1(que.getOption1());
			wrapper.setOption2(que.getOption2());
			wrapper.setOption3(que.getOption3());
			wrapper.setOption4(que.getOption4());
			wrappers.add(wrapper);
		}
		return wrappers;
	}
	public ResponseEntity<Integer> getScore(List<Response> responses) {
		int right=0;
		for(Response response:responses) {
			Question question=questionRepository.findById(response.getId()).get();
			if(response.getResponse().equals(question.getRightAnswer())) {
				right++;
			}
		}
		return new ResponseEntity<>(right,HttpStatus.OK);
	}
//	public QuestionWrapper getQuestion

}
