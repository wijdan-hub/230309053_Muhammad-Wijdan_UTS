package com.siakad.service;

import com.siakad.model.CourseGrade;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Test untuk GradeCalculator (Java 8 compatible)
 */

class GradeCalculatorTest {

    private final GradeCalculator calculator = new GradeCalculator();

    // ===================== TEST CALCULATE GPA =====================

    @Test
    void testCalculateGPA_NormalCase() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 3, 4.0),
                new CourseGrade("CS102", 2, 3.0)
        );
        double result = calculator.calculateGPA(grades);
        assertEquals(3.6, result, 0.01);
    }

    @Test
    void testCalculateGPA_EmptyList() {
        assertEquals(0.0, calculator.calculateGPA(Arrays.asList()));
    }

    @Test
    void testCalculateGPA_NullList() {
        assertEquals(0.0, calculator.calculateGPA(null));
    }

    @Test
    void testCalculateGPA_InvalidGradePoint_ThrowsException() {
        List<CourseGrade> grades = Arrays.asList(new CourseGrade("CS101", 3, 5.0));
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateGPA(grades));
    }

    @Test
    void testCalculateGPA_ZeroCredits() {
        List<CourseGrade> grades = Arrays.asList(new CourseGrade("CS101", 0, 4.0));
        assertEquals(0.0, calculator.calculateGPA(grades));
    }

    // ===================== TEST DETERMINE ACADEMIC STATUS =====================

    @Test
    void testDetermineAcademicStatus_Semester1_Active() {
        assertEquals("ACTIVE", calculator.determineAcademicStatus(2.5, 1));
    }

    @Test
    void testDetermineAcademicStatus_Semester2_Probation() {
        assertEquals("PROBATION", calculator.determineAcademicStatus(1.9, 2));
    }

    @Test
    void testDetermineAcademicStatus_Semester3_Active() {
        assertEquals("ACTIVE", calculator.determineAcademicStatus(2.3, 3)); // ✅ FIXED
    }

    @Test
    void testDetermineAcademicStatus_Semester4_Suspended() {
        assertEquals("SUSPENDED", calculator.determineAcademicStatus(1.8, 4));
    }

    @Test
    void testDetermineAcademicStatus_Semester5_Active() {
        assertEquals("ACTIVE", calculator.determineAcademicStatus(3.1, 5));
    }

    @Test
    void testDetermineAcademicStatus_Semester5_Probation() {
        assertEquals("PROBATION", calculator.determineAcademicStatus(2.3, 6));
    }

    @Test
    void testDetermineAcademicStatus_Semester5_Suspended() {
        assertEquals("SUSPENDED", calculator.determineAcademicStatus(1.5, 8));
    }

    @Test
    void testDetermineAcademicStatus_InvalidGPA_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.determineAcademicStatus(4.5, 3));
    }

    @Test
    void testDetermineAcademicStatus_InvalidSemester_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.determineAcademicStatus(3.0, 0));
    }

    // ===================== TEST CALCULATE MAX CREDITS =====================

    @Test
    void testCalculateMaxCredits_HighGPA() {
        assertEquals(24, calculator.calculateMaxCredits(3.2));
    }

    @Test
    void testCalculateMaxCredits_MidGPA() {
        assertEquals(21, calculator.calculateMaxCredits(2.7));
    }

    @Test
    void testCalculateMaxCredits_LowGPA() {
        assertEquals(18, calculator.calculateMaxCredits(2.3));
    }

    @Test
    void testCalculateMaxCredits_VeryLowGPA() {
        assertEquals(15, calculator.calculateMaxCredits(1.5));
    }

    @Test
    void testCalculateMaxCredits_InvalidGPA_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateMaxCredits(-1));
    }
}
