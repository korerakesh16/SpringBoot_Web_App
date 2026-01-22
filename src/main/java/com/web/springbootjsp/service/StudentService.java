package com.web.springbootjsp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.web.springbootjsp.model.Student;
import com.web.springbootjsp.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public Student save(Student student) {
        return repo.save(student);
    }

    public List<Student> getAll() {
        return repo.findAll();
    }
}
