package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Test untuk semua Exception di package com.siakad.exception
 * Tujuan: meningkatkan code coverage >90%
 */

class ExceptionTest {

    @Test
    void testEnrollmentExceptionConstructors() {
        EnrollmentException ex1 = new EnrollmentException("Student suspended");
        assertEquals("Student suspended", ex1.getMessage());

        EnrollmentException ex2 = new EnrollmentException("Error message", new RuntimeException("Cause"));
        assertEquals("Error message", ex2.getMessage());
        assertNotNull(ex2.getCause());
    }

    @Test
    void testStudentNotFoundExceptionConstructors() {
        StudentNotFoundException ex1 = new StudentNotFoundException("Student not found");
        assertEquals("Student not found", ex1.getMessage());

        StudentNotFoundException ex2 = new StudentNotFoundException("Missing student", new Exception("Inner"));
        assertEquals("Missing student", ex2.getMessage());
        assertNotNull(ex2.getCause());
    }

    @Test
    void testCourseNotFoundExceptionConstructors() {
        CourseNotFoundException ex1 = new CourseNotFoundException("Course not found");
        assertEquals("Course not found", ex1.getMessage());

        CourseNotFoundException ex2 = new CourseNotFoundException("Invalid course", new Throwable("Cause"));
        assertEquals("Invalid course", ex2.getMessage());
        assertNotNull(ex2.getCause());
    }

    @Test
    void testPrerequisiteNotMetExceptionConstructors() {
        PrerequisiteNotMetException ex1 = new PrerequisiteNotMetException("Prerequisite not met");
        assertEquals("Prerequisite not met", ex1.getMessage());

        PrerequisiteNotMetException ex2 = new PrerequisiteNotMetException("Missing prereq", new Throwable("Cause"));
        assertEquals("Missing prereq", ex2.getMessage());
        assertNotNull(ex2.getCause());
    }

    @Test
    void testCourseFullExceptionConstructors() {
        CourseFullException ex1 = new CourseFullException("Course full");
        assertEquals("Course full", ex1.getMessage());

        CourseFullException ex2 = new CourseFullException("Full", new Exception("Cause"));
        assertEquals("Full", ex2.getMessage());
        assertNotNull(ex2.getCause());
    }
}
