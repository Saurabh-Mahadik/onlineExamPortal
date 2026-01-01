package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity

@Data // Lombok annotation for getters, setters, toString, etc.
@NoArgsConstructor // Lombok annotation for a no-args constructor
@AllArgsConstructor
public class Answer {
	@Id
	Long aid;
	String selectedAns;
	Long testId;
	String correct;
	String studentEmail;
	
	
	
	
	
	public Answer(Long aid, String selectedAns, Long testId, String correct, String studentEmail) {
		super();
		this.aid = aid;
		this.selectedAns = selectedAns;
		this.testId = testId;
		this.correct = correct;
		this.studentEmail = studentEmail;
	}

	public Answer() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return aid;
	}
	public void setId(Long aid) {
		this.aid = aid;
	}
	public String getSelectedAns() {
		return selectedAns;
	}
	public void setSelectedAns(String selectedAns) {
		this.selectedAns = selectedAns;
	}
	public String getCorrect() {
		return correct;
	}
	public void setCorrect(String correct) {
		this.correct = correct;
	}
	public Long getAid() {
		return aid;
	}
	public void setAid(Long aid) {
		this.aid = aid;
	}

	public Long getTestId() {
		return testId;
	}

	public void setTestId(Long testId) {
		this.testId = testId;
	}

	public String getStudentEmail() {
		return studentEmail;
	}

	public void setStudentEmail(String studentEmail) {
		this.studentEmail = studentEmail;
	}

	@Override
	public String toString() {
		return "Answer [aid=" + aid + ", selectedAns=" + selectedAns + ", testId=" + testId + ", correct=" + correct
				+ ", studentEmail=" + studentEmail + "]";
	}
	
	
	
	
    
}
