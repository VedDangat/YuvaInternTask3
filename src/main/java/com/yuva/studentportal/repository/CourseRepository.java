package com.yuva.studentportal.repository;

import com.yuva.studentportal.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    Optional<Course> findByCourseName(String courseName);

    Optional<Course> findByCourseCode(String courseCode);

    boolean existsByCourseName(String courseName);

    boolean existsByCourseCode(String courseCode);

}
