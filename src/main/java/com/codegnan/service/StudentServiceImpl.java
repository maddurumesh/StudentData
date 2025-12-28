package com.codegnan.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codegnan.entity.Student;
import com.codegnan.repo.StudentRepo;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentRepo studentRepo;

	public List<Student> getAllStudents() {

		return studentRepo.findAll();
	}

	@Override
	public Optional<Student> getStudentById(Integer id) {

		return studentRepo.findById(id);
	}

	@Override
	public Student saveStudent(Student student) {

		return studentRepo.save(student);
	}

	@Override
	public void deleteStudent(Integer id) {
		studentRepo.deleteById(id);
	}

}