package com.yuva.studentportal.repository;

import com.yuva.studentportal.entity.Result;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResultRepository extends JpaRepository<Result, Long> {

    List<Result> findByStudentId(Long studentId);

    List<Result> findBySubjectContainingIgnoreCase(String subject);

    List<Result> findBySemester(String semester);

    long countByStudentId(Long studentId);

}
