package org.example;

import org.example.entity.Person;

public class Student extends Person {
    private String program;

    public Student(String personID, String personName, String program){
        super(personID, personName);
        this.program = program;
    }

    public Student() {

    }

    public String getProgram(){
        return program;
    }

    public void setProgram(String program){
        this.program = program;
    }

    @Override
    public void mainTask() {
    }

    public void displayStudent() {
        System.out.println("Student ID: " + getPersonID());
        System.out.println("Student Name: " + getPersonName());
        System.out.println("Program: " + program);
        System.out.println();


    }
}