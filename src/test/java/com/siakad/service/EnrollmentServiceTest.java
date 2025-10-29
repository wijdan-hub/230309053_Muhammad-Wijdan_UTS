package com.siakad.service;

import com.siakad.exception.*;
import com.siakad.model.Course;
import com.siakad.model.Enrollment;
import com.siakad.model.Student;
import com.siakad.repository.CourseRepository;
import com.siakad.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Unit test untuk EnrollmentService
 * Menggunakan kombinasi STUB dan MOCK
 */

@ExtendWith(MockitoExtension.class)
class EnrollmentServiceTest {

    // [MOCKITO]
    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private NotificationService notificationService;

    @Mock
    private GradeCalculator gradeCalculator;

    @InjectMocks
    private EnrollmentService enrollmentService;

    private Student student;
    private Course course;

    @BeforeEach
    void setUp() {
        student = new Student("S001", "Budi", "budi@mail.com",
                "Informatika", 3, 3.2, "ACTIVE");

        course = new Course("CS101", "Pemrograman Java", 3,
                30, 10, "Pak Andi");
    }

    // ===================== [MOCKITO TEST] ENROLL COURSE =====================

    @Test
    void testEnrollCourse_Success() {
        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("S001", "CS101")).thenReturn(true);

        Enrollment enrollment = enrollmentService.enrollCourse("S001", "CS101");

        assertNotNull(enrollment);
        assertEquals("APPROVED", enrollment.getStatus());
        verify(notificationService, times(1))
                .sendEmail(eq("budi@mail.com"), anyString(), contains("Pemrograman Java"));
        verify(courseRepository, times(1)).update(any(Course.class));
    }

    @Test
    void testEnrollCourse_StudentNotFound() {
        when(studentRepository.findById("S001")).thenReturn(null);
        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.enrollCourse("S001", "CS101"));
    }

    @Test
    void testEnrollCourse_SuspendedStudent() {
        student.setAcademicStatus("SUSPENDED");
        when(studentRepository.findById("S001")).thenReturn(student);
        assertThrows(EnrollmentException.class, () ->
                enrollmentService.enrollCourse("S001", "CS101"));
    }

    @Test
    void testEnrollCourse_CourseNotFound() {
        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(null);
        assertThrows(CourseNotFoundException.class, () ->
                enrollmentService.enrollCourse("S001", "CS101"));
    }

    @Test
    void testEnrollCourse_CourseFull() {
        course.setEnrolledCount(30);
        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(course);
        assertThrows(CourseFullException.class, () ->
                enrollmentService.enrollCourse("S001", "CS101"));
    }

    @Test
    void testEnrollCourse_PrerequisiteNotMet() {
        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("S001", "CS101")).thenReturn(false);
        assertThrows(PrerequisiteNotMetException.class, () ->
                enrollmentService.enrollCourse("S001", "CS101"));
    }

    // ===================== [STUB TEST] VALIDATE CREDIT LIMIT =====================

    @Test
    void testValidateCreditLimit_WithinLimit() {
        when(studentRepository.findById("S001")).thenReturn(student);
        when(gradeCalculator.calculateMaxCredits(anyDouble())).thenReturn(24);

        boolean result = enrollmentService.validateCreditLimit("S001", 20);
        assertTrue(result);
    }

    @Test
    void testValidateCreditLimit_ExceedsLimit() {
        when(studentRepository.findById("S001")).thenReturn(student);
        when(gradeCalculator.calculateMaxCredits(anyDouble())).thenReturn(15); // ✅ FIXED

        boolean result = enrollmentService.validateCreditLimit("S001", 20);
        assertFalse(result);
    }

    @Test
    void testValidateCreditLimit_StudentNotFound() {
        when(studentRepository.findById("S001")).thenReturn(null);
        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.validateCreditLimit("S001", 20));
    }

    // ===================== [STUB TEST] DROP COURSE =====================

    @Test
    void testDropCourse_Success() {
        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(course);

        assertDoesNotThrow(() -> enrollmentService.dropCourse("S001", "CS101"));
        verify(notificationService, times(1))
                .sendEmail(eq("budi@mail.com"), anyString(), contains("Pemrograman Java"));
        verify(courseRepository, times(1)).update(any(Course.class));
    }

    @Test
    void testDropCourse_StudentNotFound() {
        when(studentRepository.findById("S001")).thenReturn(null);
        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.dropCourse("S001", "CS101"));
    }

    @Test
    void testDropCourse_CourseNotFound() {
        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(null);
        assertThrows(CourseNotFoundException.class, () ->
                enrollmentService.dropCourse("S001", "CS101"));
    }
}
