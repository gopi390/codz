package com.edu.portal.repository;

import com.edu.portal.model.StudentProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentProgressRepository extends JpaRepository<StudentProgress, Long> {
    List<StudentProgress> findByStudentId(Long studentId);
}
