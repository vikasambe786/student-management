
package com.devops.studentmanagement.service;

import com.devops.studentmanagement.entity.Student;
import com.devops.studentmanagement.exception.ResourceNotFoundException;
import com.devops.studentmanagement.repository.StudentRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void createStudentSuccessfully() {
        Student student = new Student(
                "Rahul Sharma",
                "rahul@example.com",
                25,
                "Java"
        );

        when(studentRepository.existsByEmail(student.getEmail()))
                .thenReturn(false);

        when(studentRepository.save(student)).thenAnswer(invocation -> {
            Student saved = invocation.getArgument(0);
            saved.setId(1L);
            return saved;
        });

        Student result = studentService.createStudent(student);

        assertNotNull(result.getId());
        assertEquals("Rahul Sharma", result.getName());

        verify(studentRepository).save(student);
    }

    @Test
    void createStudentWithDuplicateEmailThrowsException() {
        Student student = new Student(
                "Rahul Sharma",
                "rahul@example.com",
                25,
                "Java"
        );

        when(studentRepository.existsByEmail(student.getEmail()))
                .thenReturn(true);

        assertThrows(
                IllegalArgumentException.class,
                () -> studentService.createStudent(student)
        );

        verify(studentRepository, never()).save(any(Student.class));
    }

    @Test
    void getStudentByIdSuccessfully() {
        Student student = new Student(
                "Rahul Sharma",
                "rahul@example.com",
                25,
                "Java"
        );

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        Student result = studentService.getStudentById(1L);

        assertEquals("Rahul Sharma", result.getName());
    }

    @Test
    void getStudentByIdThrowsExceptionWhenNotFound() {
        when(studentRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> studentService.getStudentById(100L)
        );
    }
}
