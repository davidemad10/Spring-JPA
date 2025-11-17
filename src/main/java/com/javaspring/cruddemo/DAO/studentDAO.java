package com.javaspring.cruddemo.DAO;

import com.javaspring.cruddemo.entity.Student;

import java.util.List;

public interface studentDAO {
    void save(Student thestudent);
    Student findById(Integer id);
    List<Student> findAll();
    List<Student> findByLastName(String lastName);
    void update(Student thestudent);
    void delete(Integer id);
    int dalateAll();
}
