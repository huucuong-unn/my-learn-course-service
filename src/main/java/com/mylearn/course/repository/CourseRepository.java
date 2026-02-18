package com.mylearn.course.repository;

import com.mylearn.course.model.Course;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, UUID> {

  Optional<Course> findBySlug(String slug);

  boolean existsByTitleIgnoreCase(String title);
}
