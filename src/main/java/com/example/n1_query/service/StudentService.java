package com.example.n1_query.service;

import com.example.n1_query.dto.StudentDTO;
import com.example.n1_query.entity.Course;
import com.example.n1_query.entity.Enrollment;
import com.example.n1_query.entity.Student;
import com.example.n1_query.repository.CourseRepository;
import com.example.n1_query.repository.EnrollmentRepository;
import com.example.n1_query.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StudentService {

    private final EnrollmentRepository enrollmentRepo;
    private final StudentRepository studentRepo;
    private final CourseRepository courseRepo;

    public StudentService(EnrollmentRepository enrollmentRepo,
                          StudentRepository studentRepo,
                          CourseRepository courseRepo) {
        this.enrollmentRepo = enrollmentRepo;
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
    }
    //N+1
    public List<StudentDTO> getN1() {
        List<Enrollment> list = enrollmentRepo.findAll(); // 1 query
        List<StudentDTO> result = new ArrayList<>();

        for (Enrollment e : list) {
            Student s = studentRepo.findById(e.getStudentId()).orElse(null);
            Course c = courseRepo.findById(e.getCourseId()).orElse(null);

            result.add(new StudentDTO(
                    s.getId(),
                    s.getName(),
                    c.getName(),
                    e.getScore()
            ));
        }
        return result;
    }

    //JPQL
    public List<StudentDTO> getDTO() {
        return enrollmentRepo.getAllDTO();
    }

    //Native
    public List<StudentDTO> getNative() {
        return enrollmentRepo.getAllNative()
                .stream()
                .map(o -> new StudentDTO(
                        ((Number)o[0]).longValue(),
                        (String)o[1],
                        (String)o[2],
                        ((Number)o[3]).intValue()
                ))
                .toList();
    }
}
