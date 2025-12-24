package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {
    private String name;
    private int age;
    private String studentID;

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getStudentID() {
        return studentID;
    }

    public List<String> getCourses() {
        return courses;
    }

    private List<String> courses;


    public Student(String name, int age, String studentID) {
        if(validateAge(age) && validateName(name) && validateStudentID(studentID)){
            this.name = name;
            this.age = age;
            this.studentID = studentID;
            courses = new ArrayList<String>();
        }
    }
    public void enrollCourse(String course)
    {
        if(validateCourseName(course)){
            if(courses.contains(course)){
                System.err.println("Student already enrolled in the course "+course);
            }
            else{
                courses.add(course);
                System.out.println("Student is enrolled to "+course+" Successfully");}
        }
        else
            System.err.println("Invalid course name");

    }
    public boolean validateCourseName(String course)
    {
        if(course.equalsIgnoreCase("Java")||course.equalsIgnoreCase("DSA")|| course.equalsIgnoreCase("DevOps"))
        {
            return true;
        }
        else return false;
    }

    public void printStudentInfo()
    {
        System.out.println("***** Student Data ***** ");
        System.out.println("Student Name: "+name);
        System.out.println("Student Age: "+age);
        System.out.println("Student Id: "+studentID);
        System.out.println("Student courses: "+courses);

    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", studentID='" + studentID + '\'' +
                ", courses=" + courses +
                '}';
    }

    public boolean validateAge(int age)
    {
        if(age>=19 && age<=35)
        {
            return true;
        }
        else{
            System.err.println("Invalid age!!");
            return false;
        }
    }

    public boolean validateName(String name) {
        String nameR = "^[a-zA-Z\\s]+$";
        Pattern nameP=Pattern.compile(nameR);
        Matcher nameM = nameP.matcher(name);
        if(nameM.matches())
        {
            return true;
        }
        else{
            System.err.println("Invalid name");
            return false;}
    }

    public boolean validateStudentID(String studentID) {
        String nameR = "S-\\d+$";
        Pattern nameP=Pattern.compile(nameR);
        Matcher nameM = nameP.matcher(studentID);
        if(nameM.matches())
        {
            return true;
        }
        else{
            System.err.println("Invalid studentID");
            return false;}
    }

}
