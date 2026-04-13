package com.example.n1_query.repository;

import com.example.n1_query.entity.Course;
import com.example.n1_query.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
