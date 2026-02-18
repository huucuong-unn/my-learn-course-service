-- V1__Create_categories_and_courses.sql
-- Creates the foundational tables for the course service.

-- Ensure we operate within the dedicated schema
-- SET search_path TO course_service;

-- 1. Course Categories (e.g., Programming, Design, Business)
CREATE TABLE categories (
                            id UUID PRIMARY KEY,
                            name VARCHAR(100) NOT NULL UNIQUE,
                            slug VARCHAR(100) NOT NULL UNIQUE,
                            description TEXT,
                            created_at TIMESTAMP WITH TIME ZONE NOT NULL,
                            updated_at TIMESTAMP WITH TIME ZONE NOT NULL
);

-- 2. Courses Table
-- This is the main entity defining a course.
CREATE TABLE courses (
                         id UUID PRIMARY KEY,
                         title VARCHAR(255) NOT NULL,
                         slug VARCHAR(255) NOT NULL UNIQUE,
                         description TEXT,
                         summary VARCHAR(500),

    -- Foreign key to the categories table
                         category_id UUID NOT NULL REFERENCES categories(id),

    -- User ID of the instructor who created the course (from user-service)
                         instructor_id UUID NOT NULL,

    -- Price in USD cents
                         price_cents INTEGER NOT NULL DEFAULT 0,

    -- Current status of the course
                         status VARCHAR(50) NOT NULL DEFAULT 'DRAFT',

    -- Timestamps
                         created_at TIMESTAMP WITH TIME ZONE NOT NULL,
                         updated_at TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE UNIQUE INDEX idx_courses_slug ON courses (slug);
CREATE INDEX idx_courses_instructor ON courses (instructor_id);