package org.example;

import org.example.entity.Person;

public class Instructor extends Person {
    String courses;

    public String getCourses() {
        return courses;
    }

    public void setCourses(String courses) {
        this.courses = courses;
    }

    public void getCourse(){
        String course;
    }

    public void setCourse(String course){
        this.courses = course;
    }

    @Override
    public void mainTask() {

    }
}