package com.rt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rt.dao.StudentDao;
import com.rt.entity.Student;

@Service
public class StudentService {
	@Autowired
	StudentDao studentDao;

	public boolean addStudnet(Student std) {
		return studentDao.addStudnet(std);
	}

	public List<Student> findAllStd() {
		return studentDao.findAllStd();

	}

	public void updateStudent(Student std) {
		studentDao.updateStudent(std);

	}

	public void deleteStudent(int id) {
		studentDao.deleteStudent(id);

	}

}
