package com.zjgsu.sjs.catalog.service;

import com.zjgsu.sjs.catalog.exception.BadRequestException;
import com.zjgsu.sjs.catalog.exception.ConflictException;
import com.zjgsu.sjs.catalog.exception.ResourceNotFoundException;
import com.zjgsu.sjs.catalog.model.Course;
import com.zjgsu.sjs.catalog.repository.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> listAll() {
        return courseRepository.findAll();
    }

    public Course getById(String id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
    }

    public Course getByCode(String code) {
        return courseRepository.findByCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
    }

    @Transactional
    public Course create(Course course) {
        if (course.getCode() == null || course.getCode().isBlank()) {
            throw new BadRequestException("Course code is required");
        }
        if (courseRepository.existsByCode(course.getCode())) {
            throw new ConflictException("Course code already exists");
        }
        course.setId(null); // 让 @PrePersist 生成
        return courseRepository.save(course);
    }

    @Transactional
    public Course update(String id, Course update) {
        Course c = getById(id);
        if (update.getCode() == null || update.getCode().isBlank()) {
            throw new BadRequestException("Course code is required");
        }
        if (!update.getCode().equals(c.getCode()) && courseRepository.existsByCode(update.getCode())) {
            throw new ConflictException("Course code already exists");
        }
        c.setCode(update.getCode());
        c.setTitle(update.getTitle());
        c.setInstructor(update.getInstructor());
        c.setSchedule(update.getSchedule());
        c.setCapacity(update.getCapacity());
        c.setEnrolled(update.getEnrolled() != null ? update.getEnrolled() : c.getEnrolled());
        return courseRepository.save(c);
    }

    @Transactional
    public Course updateEnrolled(String id, Integer newEnrolled) {
        if (newEnrolled == null || newEnrolled < 0) {
            throw new BadRequestException("enrolled must be >= 0");
        }
        Course c = getById(id);
        if (c.getCapacity() != null && newEnrolled > c.getCapacity()) {
            throw new BadRequestException("enrolled cannot be greater than capacity");
        }
        c.setEnrolled(newEnrolled);
        return courseRepository.save(c);
    }

    @Transactional
    public void delete(String id) {
        Course c = getById(id);
        courseRepository.delete(c);
    }
}
