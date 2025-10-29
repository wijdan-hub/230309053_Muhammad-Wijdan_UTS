package com.siakad.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk semua class model: Course, Student, Enrollment, dan CourseGrade
 * Tujuan: mencapai coverage > 90% (termasuk semua konstruktor dan getter/setter)
 */
class ModelTest {

    // ===================== COURSE =====================
    @Test
    void testCourse_AllMethods() {
        Course course = new Course();
        course.setCourseCode("CS101");
        course.setCourseName("Pemrograman Java");
        course.setCredits(3);
        course.setCapacity(30);
        course.setEnrolledCount(25);
        course.setLecturer("Dr. Andi");

        assertEquals("CS101", course.getCourseCode());
        assertEquals("Pemrograman Java", course.getCourseName());
        assertEquals(3, course.getCredits());
        assertEquals(30, course.getCapacity());
        assertEquals(25, course.getEnrolledCount());
        assertEquals("Dr. Andi", course.getLecturer());

        course.addPrerequisite("CS100");
        assertTrue(course.getPrerequisites().contains("CS100"));

        Course course2 = new Course("CS102", "Struktur Data", 4, 40, 20, "Dr. Budi");
        assertEquals("CS102", course2.getCourseCode());
        assertEquals("Struktur Data", course2.getCourseName());
        assertEquals(4, course2.getCredits());
        assertEquals(40, course2.getCapacity());
        assertEquals(20, course2.getEnrolledCount());
        assertEquals("Dr. Budi", course2.getLecturer());
    }

    // ===================== STUDENT =====================
    @Test
    void testStudent_AllMethods() {
        Student s = new Student();
        s.setStudentId("S001");
        s.setName("Budi");
        s.setEmail("budi@example.com");
        s.setMajor("Informatika");
        s.setSemester(3);
        s.setGpa(3.45);
        s.setAcademicStatus("ACTIVE");

        assertEquals("S001", s.getStudentId());
        assertEquals("Budi", s.getName());
        assertEquals("budi@example.com", s.getEmail());
        assertEquals("Informatika", s.getMajor());
        assertEquals(3, s.getSemester());
        assertEquals(3.45, s.getGpa());
        assertEquals("ACTIVE", s.getAcademicStatus());

        Student s2 = new Student("S002", "Ani", "ani@example.com", "Sistem Informasi", 4, 2.9, "PROBATION");
        assertEquals("S002", s2.getStudentId());
        assertEquals("Ani", s2.getName());
        assertEquals("ani@example.com", s2.getEmail());
        assertEquals("Sistem Informasi", s2.getMajor());
        assertEquals(4, s2.getSemester());
        assertEquals(2.9, s2.getGpa());
        assertEquals("PROBATION", s2.getAcademicStatus());
    }

    // ===================== COURSE GRADE =====================
    @Test
    void testCourseGrade_AllMethods() {
        CourseGrade grade = new CourseGrade();
        grade.setCourseCode("CS101");
        grade.setCredits(3);
        grade.setGradePoint(3.5);

        assertEquals("CS101", grade.getCourseCode());
        assertEquals(3, grade.getCredits());
        assertEquals(3.5, grade.getGradePoint());

        CourseGrade grade2 = new CourseGrade("CS102", 2, 4.0);
        assertEquals("CS102", grade2.getCourseCode());
        assertEquals(2, grade2.getCredits());
        assertEquals(4.0, grade2.getGradePoint());
    }

    // ===================== ENROLLMENT =====================
    @Test
    void testEnrollment_AllMethods() {
        Enrollment e = new Enrollment();
        e.setEnrollmentId("ENR-001");
        e.setStudentId("S001");
        e.setCourseCode("CS101");
        e.setEnrollmentDate(LocalDateTime.of(2025, 10, 28, 10, 0));
        e.setStatus("ACTIVE");

        assertEquals("ENR-001", e.getEnrollmentId());
        assertEquals("S001", e.getStudentId());
        assertEquals("CS101", e.getCourseCode());
        assertEquals(LocalDateTime.of(2025, 10, 28, 10, 0), e.getEnrollmentDate());
        assertEquals("ACTIVE", e.getStatus());
    }

    @Test
    void testEnrollmentConstructor_WithAllParameters() {
        LocalDateTime date = LocalDateTime.of(2025, 10, 28, 9, 0);
        Enrollment e = new Enrollment("ENR-999", "S002", "CS202", date, "PENDING");

        assertEquals("ENR-999", e.getEnrollmentId());
        assertEquals("S002", e.getStudentId());
        assertEquals("CS202", e.getCourseCode());
        assertEquals(date, e.getEnrollmentDate());
        assertEquals("PENDING", e.getStatus());
    }
}
