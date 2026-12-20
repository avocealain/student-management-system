package com.alain;

import java.util.ArrayList;
import java.util.List;


public class StudentService {

    private List<Student> students = new ArrayList<>();

    // Ajouter un étudiant
    public void addStudent(Student student) {

        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        if (findStudentById(student.getId()) != null) {
            throw new IllegalArgumentException("Student ID already exists");
        }

        if (student.getAverage() < 0 || student.getAverage() > 20) {
            throw new IllegalArgumentException("Average must be between 0 and 20");
        }

        students.add(student);
    }

    // Rechercher un étudiant par son identifiant
    public Student findStudentById(int id) {

        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }

    //Recherche avancée d'étudiants par nom ou prénom

    public List<Student> searchByName(String query) {

        if (query == null || query.isBlank()) {
        return List.of();
        }

        String searchTerm = query.trim().toLowerCase();

        return students.stream()
            .filter(student ->
                student.getFullName()
                    .toLowerCase()
                    .contains(searchTerm)
            )
            .toList();
    }


    // Afficher tous les étudiants
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    // Supprimer un étudiant
    public boolean removeStudent(int id) {
        return students.removeIf(student -> student.getId() == id);
    }

    // Calculer la moyenne générale de la classe
    public double calculateClassAverage() {

        if (students.isEmpty()) {
            return 0;
        }

        double total = 0;

        for (Student student : students) {
            total += student.getAverage();
        }

        return total / students.size();
    }


    // Compter le nombre total d'étudiants
    public int countStudents() {
    return students.size();
    }
}