package com.mylearn.course.service;

import com.mylearn.common.dto.course.CategoryResponse;
import com.mylearn.common.dto.course.CourseCreateRequest;
import com.mylearn.common.dto.course.CourseResponse;
import com.mylearn.common.enums.CourseStatus;
import com.mylearn.course.model.Category;
import com.mylearn.course.model.Course;
import com.mylearn.course.repository.CategoryRepository;
import com.mylearn.course.repository.CourseRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CourseService {

  private final CourseRepository courseRepository;
  private final CategoryRepository categoryRepository;

  @Transactional
  public CourseResponse createCourse(UUID instructorId, CourseCreateRequest request) {
    log.info("Creating course: {} for instructor: {}", request.getTitle(), instructorId);

    Category category = categoryRepository.findById(request.getCategoryId())
        .orElseThrow(() -> new RuntimeException("Category not found"));

    Course course = new Course();
    course.setTitle(request.getTitle());
    course.setSlug(generateSlug(request.getTitle()));
    course.setDescription(request.getDescription());
    course.setSummary(request.getSummary());
    course.setCategory(category);
    course.setInstructorId(instructorId);
    course.setPriceCents(request.getPriceCents());
    course.setStatus(CourseStatus.DRAFT);

    Course savedCourse = courseRepository.save(course);
    return mapToResponse(savedCourse);
  }

  public List<CourseResponse> getAllPublishedCourses() {
    // In a real app, you'd use a repository method for status = PUBLISHED
    return courseRepository.findAll().stream()
        .map(this::mapToResponse)
        .collect(Collectors.toList());
  }

  public CourseResponse getCourseBySlug(String slug) {
    Course course = courseRepository.findBySlug(slug)
        .orElseThrow(() -> new RuntimeException("Course not found"));
    return mapToResponse(course);
  }

  private String generateSlug(String title) {
    return title.toLowerCase()
        .replaceAll("[^a-z0-9\\s]", "")
        .replaceAll("\\s+", "-") + "-" + UUID.randomUUID().toString().substring(0, 8);
  }

  private CourseResponse mapToResponse(Course course) {
    return CourseResponse.builder()
        .id(course.getId())
        .title(course.getTitle())
        .slug(course.getSlug())
        .description(course.getDescription())
        .summary(course.getSummary())
        .instructorId(course.getInstructorId())
        .priceCents(course.getPriceCents())
        .status(course.getStatus())
        .category(
            CategoryResponse.builder()
                .id(course.getCategory().getId())
                .name(course.getCategory().getName())
                .slug(course.getCategory().getSlug())
                .build()
        )
        .build();
  }
}
