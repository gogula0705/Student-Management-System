package com.student.management;

import java.util.Arrays;

public class Student {
	private int studentId;
    private String name;
    private int age;
    private String gender;
    private String department;
    private int year;

    // Academic Details
    private int numberOfSubjects;
    private int[] marks;

    // Calculated Fields
    private int totalMarks;
    private double average;
    private double percentage;
    private String grade;
    private boolean pass;

    // Constructor
    public Student(int studentId, String name, int age, String gender,
                   String department, int year,
                   int numberOfSubjects, int[] marks) {

        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.department = department;
        this.year = year;
        this.numberOfSubjects = numberOfSubjects;
        this.marks = marks;

        calculateResult();
    }

    // Calculate Total, Average, Percentage, Grade and Pass/Fail
    private void calculateResult() {

        totalMarks = 0;
        pass = true;

        for (int mark : marks) {

            totalMarks += mark;

            if (mark < 40) {
                pass = false;
            }
        }

        average = (double) totalMarks / numberOfSubjects;
        percentage = average;

        if (average >= 90)
            grade = "O";
        else if (average >= 80)
            grade = "A+";
        else if (average >= 70)
            grade = "A";
        else if (average >= 60)
            grade = "B";
        else if (average >= 50)
            grade = "C";
        else if (average >= 40)
            grade = "D";
        else
            grade = "F";
    }

    // Getters
    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getDepartment() {
        return department;
    }

    public int getYear() {
        return year;
    }

    public int getNumberOfSubjects() {
        return numberOfSubjects;
    }

    public int[] getMarks() {
        return marks;
    }

    public int getTotalMarks() {
        return totalMarks;
    }

    public double getAverage() {
        return average;
    }

    public double getPercentage() {
        return percentage;
    }

    public String getGrade() {
        return grade;
    }

    public boolean isPass() {
        return pass;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setMarks(int[] marks) {
        this.marks = marks;
        this.numberOfSubjects = marks.length;
        calculateResult();
    }

    @Override
    public String toString() {

        return "\n==========================================" +
               "\nStudent ID       : " + studentId +
               "\nName             : " + name +
               "\nAge              : " + age +
               "\nGender           : " + gender +
               "\nDepartment       : " + department +
               "\nYear             : " + year +
               "\nSubjects         : " + numberOfSubjects +
               "\nMarks            : " + Arrays.toString(marks) +
               "\nTotal Marks      : " + totalMarks +
               "\nAverage          : " + String.format("%.2f", average) +
               "\nPercentage       : " + String.format("%.2f", percentage) + "%" +
               "\nGrade            : " + grade +
               "\nResult           : " + (pass ? "PASS" : "FAIL") +
               "\n==========================================";
    }
}
