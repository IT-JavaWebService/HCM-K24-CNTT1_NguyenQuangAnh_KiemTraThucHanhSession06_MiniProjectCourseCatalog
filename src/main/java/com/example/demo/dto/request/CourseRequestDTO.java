package com.example.demo.dto.request;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CourseRequestDTO {
    private String fullName;
    private String email;
    private Double gpa;
    private Long id;
    private String courseName;
    private String description;
    private Integer credits;

}