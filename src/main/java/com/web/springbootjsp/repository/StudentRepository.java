package com.web.springbootjsp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.web.springbootjsp.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
