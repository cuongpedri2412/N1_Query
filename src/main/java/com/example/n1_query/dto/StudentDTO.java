package com.example.n1_query.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
public class StudentDTO {
    private Long studentId;
    private String studentName;
    private String courseName;
    private int score;

}
