package com.codegnan.service;

import java.util.List;
import java.util.Optional;

import com.codegnan.entity.Student;

public interface StudentService {
	List<Student> getAllStudents();

	Optional<Student> getStudentById(Integer id);

	Student saveStudent(Student student);

	void deleteStudent(Integer id);
}
