package org.example;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static List<Student> studentList;

    public static void main(String[] args) {
        System.out.println("********************* Student Management System *********************");
        System.out.println("***** WELCOME *****");

        studentList = new ArrayList<Student>();
        Student s1 = new Student("Kajal P", 22, "S-1");
        s1.enrollCourse("Java");
        s1.enrollCourse("DSA");
        s1.enrollCourse("devOps");
        Student s2 = new Student("Ritu", 24,"S-2");
        s2.enrollCourse("DSA");
        Student s3 = new Student("Sagar", 29, "S-3");
        s3.enrollCourse("DevOps");

        studentList.add(s1);
        studentList.add(s2);
        studentList.add(s3);

        System.out.println(findStudentByID("S-1"));
        sortStudentList();
    }

    private static void sortStudentList() {
        Comparator<Student> studentComparator = new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return o1.getName().compareTo(o2.getName());
            }};
            Collections.sort(studentList, studentComparator);
            System.out.println(studentList);
        }

    public static Student findStudentByID(String studentID)
    {
        Student result = studentList.stream().filter(x->x.getStudentID().equalsIgnoreCase(studentID))
                .findFirst()
                .orElseThrow(()-> new RuntimeException("No data"));
        return result;
    }
}