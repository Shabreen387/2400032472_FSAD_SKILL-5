package com.klef.fsad.SpringAutowireDemo;

import org.springframework.stereotype.Component;

@Component
public class Certification {
	int id;
	String name;
	String dateOfCompletion;
	public Certification()
	{
		id = 101;
		name = "Full Stack Development";
		dateOfCompletion = "20-03-2026";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDateOfCompletion() {
		return dateOfCompletion;
	}
	public void setDateOfCompletion(String dateOfCompletion) {
		this.dateOfCompletion = dateOfCompletion;
	}
@Override
	public String toString()
	{
		return "Certification ID : " + id +
			   "\nCertification Name : " + name +
			   "\nDate Of Completion : " + dateOfCompletion;
	}
	
}
