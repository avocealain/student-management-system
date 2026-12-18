package com.alain;

public class Student {

    private int id;
    private String fullName;
    private String email;
    private double average;

    public Student(int id, String fullName, String email, double average) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.average = average;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public double getAverage() {
        return average;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", average=" + average +
                '}';
    }
}