package org.example;

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();
        student1.setPersonID("000123");
        student1.setPersonName("John Doe");
        student1.setProgram("Information Technology");

        Student s2 = new Student();
        s2.setPersonID("000124");
        s2.setPersonName("Jane Doe");
        s2.setProgram("Information Technology");

        student1.displayStudent();
        s2.displayStudent();


        Course c1 = new Course();
        c1.setCourseID("00001");
        c1.setCourseName("Integrative Programming");
        c1.setProgram("Information Technology");

        c1.displayCourse();
    }
}
