package com.example.demo.service;

import com.example.demo.dto.request.CourseRequestDTO;
import com.example.demo.dto.response.CourseResponseDTO;
import com.example.demo.entity.Course;
import com.example.demo.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    private CourseResponseDTO toResponseDTO(Course course) {
        if (course == null) return null;
        CourseResponseDTO dto = new CourseResponseDTO();
        dto.setId(course.getId());
        dto.setCourseName(course.getCourseName());
        dto.setDescription(course.getDescription());
        dto.setCredits(course.getCredits());
        return dto;
    }

    public List<CourseResponseDTO> getAllCourses() {
        return courseRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public Optional<CourseResponseDTO> getCourseById(Long id) {
        return courseRepository.findById(id).map(this::toResponseDTO);
    }

    public CourseResponseDTO createCourse(CourseRequestDTO request) {
        Course course = new Course();
        course.setCourseName(request.getCourseName());
        course.setDescription(request.getDescription());
        course.setCredits(request.getCredits());
        return toResponseDTO(courseRepository.save(course));
    }

    public Optional<CourseResponseDTO> updateCourseFull(Long id, CourseRequestDTO request) {
        return courseRepository.findById(id).map(existingCourse -> {
            existingCourse.setCourseName(request.getCourseName());
            existingCourse.setDescription(request.getDescription());
            existingCourse.setCredits(request.getCredits());
            return toResponseDTO(courseRepository.save(existingCourse));
        });
    }

    public Optional<CourseResponseDTO> updateCoursePartial(Long id, Map<String, Object> updates) {
        return courseRepository.findById(id).map(existingCourse -> {
            if (updates.containsKey("courseName")) {
                existingCourse.setCourseName((String) updates.get("courseName"));
            }
            if (updates.containsKey("description")) {
                existingCourse.setDescription((String) updates.get("description"));
            }
            if (updates.containsKey("credits")) {
                existingCourse.setCredits(Integer.valueOf(updates.get("credits").toString()));
            }
            return toResponseDTO(courseRepository.save(existingCourse));
        });
    }

    public boolean deleteCourse(Long id) {
        if (courseRepository.existsById(id)) {
            courseRepository.deleteById(id);
            return true;
        }
        return false;
    }
}