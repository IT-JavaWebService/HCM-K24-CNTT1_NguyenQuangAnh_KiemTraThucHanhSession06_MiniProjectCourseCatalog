package com.example.demo.mapper;

import com.example.demo.dto.request.CourseRequestDTO;
import com.example.demo.dto.response.CourseResponseDTO;
import com.example.demo.entity.Course;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public Course toEntity(CourseRequestDTO request) {
        if (request == null) return null;
        Course student = new Course();
        student.setFullName(request.getFullName());
        student.setEmail(request.getEmail());
        student.setGpa(request.getGpa());
        return student;
    }

    public CourseResponseDTO toResponse(Course student) {
        if (student == null) return null;
        CourseResponseDTO response = new CourseResponseDTO();
        response.setId(student.getId());
        response.setFullName(student.getFullName());
        response.setEmail(student.getEmail());
        response.setGpa(student.getGpa());
        return response;
    }
}