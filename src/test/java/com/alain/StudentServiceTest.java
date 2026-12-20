package com.alain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class StudentServiceTest {

    private StudentService studentService;

    @BeforeEach
    void setUp() {
        studentService = new StudentService();
    }

    
    @Test
    void shouldAddStudentSuccessfully() {
        Student student = new Student(
                1, "Alain Gounou", "alain@example.com", 16.5
        );

        studentService.addStudent(student);

        assertEquals(1, studentService.getAllStudents().size());
    }

   
    @Test
    void shouldFindStudentById() {
        Student student = new Student(
                1, "Alain Gounou", "alain@example.com", 16.5
        );

        studentService.addStudent(student);

        Student found = studentService.findStudentById(1);

        assertNotNull(found);
        assertEquals("Alain Gounou", found.getFullName());
    }

    
    @Test
    void shouldRejectDuplicateStudentId() {
        studentService.addStudent(
                new Student(1, "Alain", "alain@example.com", 15)
        );

        assertThrows(IllegalArgumentException.class, () ->
                studentService.addStudent(
                        new Student(1, "Jean", "jean@example.com", 14)
                )
        );
    }

   
    @Test
    void shouldRejectInvalidAverage() {
        Student student = new Student(
                2, "Jean", "jean@example.com", 25
        );

        assertThrows(IllegalArgumentException.class, () ->
                studentService.addStudent(student)
        );
    }

    
    @Test
    void shouldRemoveStudentSuccessfully() {
        studentService.addStudent(
                new Student(1, "Alain", "alain@example.com", 16)
        );

        boolean removed = studentService.removeStudent(1);

        assertTrue(removed);
        assertEquals(0, studentService.getAllStudents().size());
    }

    
    @Test
    void shouldCalculateClassAverage() {
        studentService.addStudent(
                new Student(1, "Alain", "alain@example.com", 16)
        );

        studentService.addStudent(
                new Student(2, "Jean", "jean@example.com", 14)
        );

        assertEquals(15.0, studentService.calculateClassAverage(), 0.001);
    }

        
        @Test
        void shouldCountStudentsCorrectly() {
        studentService.addStudent(
                new Student(1, "Alain", "alain@example.com", 16)
        );

        studentService.addStudent(
                new Student(2, "Jean", "jean@example.com", 14)
        );

        assertEquals(2, studentService.countStudents());
    }

        @Test
        void shouldFindStudentByPartialName() {
        studentService.addStudent(
                new Student(1, "Alain Gounou", "alain@example.com", 16.5)
        );

        List<Student> results = studentService.searchByName("alain");

        assertEquals(1, results.size());
        assertEquals("Alain Gounou", results.get(0).getFullName());
        }

        @Test
        void shouldIgnoreCaseWhenSearching() {
        studentService.addStudent(
                new Student(1, "Alain Gounou", "alain@example.com", 16.5)
        );

        List<Student> results = studentService.searchByName("GOUNOU");

        assertEquals(1, results.size());
        }

        @Test
        void shouldReturnEmptyListWhenStudentDoesNotExist() {
        List<Student> results = studentService.searchByName("Sophie");

        assertTrue(results.isEmpty());
        }

        @Test
        void shouldReturnEmptyListForNullQuery() {
        List<Student> results = studentService.searchByName(null);

        assertTrue(results.isEmpty());
        }

        @Test
        void shouldReturnEmptyListForBlankQuery() {
        List<Student> results = studentService.searchByName("   ");

        assertTrue(results.isEmpty());
        }
}