package com.example.n1_query.controller;

import com.example.n1_query.dto.StudentDTO;
import com.example.n1_query.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/n1")
    public List<StudentDTO> n1() {
        return service.getN1();
    }

    @GetMapping("/dto")
    public List<StudentDTO> dto() {
        return service.getDTO();
    }

    @GetMapping("/native")
    public List<StudentDTO> nativeQuery() {
        return service.getNative();
    }
}
