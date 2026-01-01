package com.example.demo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
	
	public List<Answer> findByTestIdAndStudentEmail(Long id,String email);

}
