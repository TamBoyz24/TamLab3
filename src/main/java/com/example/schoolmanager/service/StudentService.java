package com.example.schoolmanager.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.schoolmanager.model.Student;
import com.example.schoolmanager.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    // lấy tất cả sinh viên
    public List<Student> getAll() {
        return repo.findAll();
    }

    // thêm sinh viên
    public Student create(Student student) {
        return repo.save(student);
    }

    // xóa sinh viên
    public void delete(Long id) {
        repo.deleteById(id);
    }

    // tìm theo id
    public Student getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    // cập nhật sinh viên
    public Student update(Long id, Student student) {

        Student old = repo.findById(id).orElse(null);

        if (old != null) {
            old.setName(student.getName());
            old.setAge(student.getAge());
            old.setMajor(student.getMajor());
            return repo.save(old);
        }

        return null;
    }
}