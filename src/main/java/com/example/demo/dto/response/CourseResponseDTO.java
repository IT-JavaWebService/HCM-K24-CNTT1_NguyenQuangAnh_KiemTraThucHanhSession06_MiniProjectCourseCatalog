package com.example.demo.dto.response;


import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JacksonXmlRootElement(localName = "course")
public class CourseResponseDTO {
    private Long id;
    private String courseName;
    private String description;
    private Integer credits;
    private String fullName;
    private String email;
    private Double gpa;

}