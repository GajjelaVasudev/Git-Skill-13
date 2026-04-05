package com.example.backend12.service;

import com.example.backend12.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.backend12.repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public Student add(Student s) {
        return repo.save(s);
    }

    public List<Student> getAll() {
        return repo.findAll();
    }

    public Student update(Long id, Student s) {
        Student old = repo.findById(id).orElseThrow();
        old.setName(s.getName());
        old.setEmail(s.getEmail());
        old.setCourse(s.getCourse());
        return repo.save(old);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
