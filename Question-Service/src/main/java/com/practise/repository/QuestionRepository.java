package com.practise.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.practise.model.Question;

@Repository
public interface QuestionRepository extends JpaRepository<Question,Integer>{
	public List<Question> findByCategory(String category);
	@Query(value="SELECT q.id FROM question q where q.category=:category ORDER BY RAND() LIMIT :numQ",nativeQuery=true)
	List<Integer> findRandomQuestionByCategory(String category,int numQ);
	
}