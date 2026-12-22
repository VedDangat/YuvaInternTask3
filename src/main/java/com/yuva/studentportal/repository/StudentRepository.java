package com.yuva.studentportal.repository;

import com.yuva.studentportal.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);

    List<Student> findByNameContainingIgnoreCase(String name);

    List<Student> findByEmailContainingIgnoreCase(String email);

    @Query("""
           SELECT s FROM Student s
           WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
              OR LOWER(s.email) LIKE LOWER(CONCAT('%', :keyword, '%'))
              OR LOWER(s.phone) LIKE LOWER(CONCAT('%', :keyword, '%'))
           ORDER BY s.id DESC
           """)
    List<Student> searchStudents(@Param("keyword") String keyword);

    long count();
}