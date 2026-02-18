package com.mylearn.course.controller;

import com.mylearn.common.dto.course.CourseCreateRequest;
import com.mylearn.common.dto.course.CourseResponse;
import com.mylearn.course.service.CourseService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {

  private final CourseService courseService;

  /**
   * GET /api/v1/courses
   * Returns a list of all courses.
   */
  @GetMapping
  public ResponseEntity<List<CourseResponse>> getAllCourses() {
    return ResponseEntity.ok(courseService.getAllPublishedCourses());
  }

  /**
   * GET /api/v1/courses/{slug}
   * Returns details for a specific course by slug.
   */
  @GetMapping("/{slug}")
  public ResponseEntity<CourseResponse> getCourse(@PathVariable("slug") String slug) {
    return ResponseEntity.ok(courseService.getCourseBySlug(slug));
  }

  @PostMapping
  public ResponseEntity<CourseResponse> createCourse(
      @RequestHeader("X-User-Id") String userId,
      @RequestBody CourseCreateRequest request) {

    CourseResponse response = courseService.createCourse(UUID.fromString(userId), request);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }
}
