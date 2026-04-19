package com.klef.fsad.SpringAutowireDemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main(String[] args) 
    {
        ApplicationContext context =
        new ClassPathXmlApplicationContext("applicationContext.xml");

        Student s = context.getBean(Student.class);

        s.setId(501);
        s.setName("Sajidha");
        s.setGender("Female");

        System.out.println("Student ID : " + s.getId());
        System.out.println("Student Name : " + s.getName());
        System.out.println("Gender : " + s.getGender());

        System.out.println("\nCertification Details");
        System.out.println("Certification ID : " + s.getCertification().getId());
        System.out.println("Certification Name : " + s.getCertification().getName());
        System.out.println("Date Of Completion : " + s.getCertification().getDateOfCompletion());
    }
}