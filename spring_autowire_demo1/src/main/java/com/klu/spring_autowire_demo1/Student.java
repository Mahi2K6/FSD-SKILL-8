package com.klu.spring_autowire_demo1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Student {

    @Autowired
    private Course course;

    public void display() {
        System.out.println("Course: " + course.getCourseName());
    }
}