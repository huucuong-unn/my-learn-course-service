package com.mylearn.course.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import com.mylearn.common.enums.CourseStatus;

import java.time.Instant;
import java.util.UUID;

/**
 * JPA Entity representing a Course structure and metadata.
 */
@Entity
@Table(name = "courses")
@Getter
@Setter
@ToString
public class Course {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(nullable = false, length = 255)
  private String title;

  @Column(nullable = false, unique = true, length = 255)
  private String slug;

  @Column(columnDefinition = "TEXT")
  private String description;

  @Column(length = 500)
  private String summary;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "category_id", nullable = false)
  private Category category;

  // Instructor ID links to the UserProfile in the user-service
  @Column(name = "instructor_id", nullable = false)
  private UUID instructorId;

  @Column(name = "price_cents", nullable = false)
  private Integer priceCents;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private CourseStatus status;

  @CreationTimestamp
  @Column(nullable = false, updatable = false)
  private Instant createdAt;

  @UpdateTimestamp
  @Column(nullable = false)
  private Instant updatedAt;
}