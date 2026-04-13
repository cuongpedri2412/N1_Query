package com.example.n1_query.repository;

import com.example.n1_query.dto.StudentDTO;
import com.example.n1_query.entity.Course;
import com.example.n1_query.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    //JPQL
    @Query("SELECT new com.example.n1_query.dto.StudentDTO(s.id, s.name, c.name, e.score) " +
            "FROM Enrollment e " +
            "JOIN Student s ON e.studentId = s.id " +
            "JOIN Course c ON e.courseId = c.id")
    List<StudentDTO> getAllDTO();

    //Native
    @Query(value = "SELECT s.id, s.name, c.name, e.score " +
            "FROM enrollment e " +
            "JOIN student s ON e.student_id = s.id " +
            "JOIN course c ON e.course_id = c.id",
            nativeQuery = true)
    List<Object[]> getAllNative();

}
