package com.klu.spring_autowire_demo1;

import org.springframework.stereotype.Component;

@Component
public class Course {

    public String getCourseName() {
        return "Spring Framework (Annotation)";
    }
}
