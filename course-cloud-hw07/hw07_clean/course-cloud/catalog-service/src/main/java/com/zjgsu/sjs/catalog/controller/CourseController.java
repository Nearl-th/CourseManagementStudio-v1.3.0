package com.zjgsu.sjs.catalog.controller;

import com.zjgsu.sjs.catalog.common.ApiResponse;
import com.zjgsu.sjs.catalog.model.Course;
import com.zjgsu.sjs.catalog.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ApiResponse<List<Course>> listAll() {
        return ApiResponse.success(courseService.listAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<Course> getById(@PathVariable String id) {
        return ApiResponse.success(courseService.getById(id));
    }

    @GetMapping("/code/{code}")
    public ApiResponse<Course> getByCode(@PathVariable String code) {
        return ApiResponse.success(courseService.getByCode(code));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> create(@RequestBody Course course) {
        Course c = courseService.create(course);
        return ResponseEntity.status(201).body(ApiResponse.created(c));
    }

    @PutMapping("/{id}")
    public ApiResponse<Course> update(@PathVariable String id, @RequestBody Course course) {
        return ApiResponse.success(courseService.update(id, course));
    }

    // 仅更新 enrolled 字段，供 enrollment-service 调用
    @PutMapping("/{id}/enrolled")
    public ApiResponse<Course> updateEnrolled(@PathVariable String id, @RequestBody Map<String, Integer> body) {
        Integer enrolled = body.get("enrolled");
        return ApiResponse.success(courseService.updateEnrolled(id, enrolled));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        courseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
