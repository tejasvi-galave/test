package com.rt.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.rt.entity.Student;

@Repository
public class StudentDao {
	@Autowired
	JdbcTemplate template;

	public boolean addStudnet(Student std) {
		Object[] args = { std.getName(), std.getEmail(), std.getMarks() };
		String sql = "insert into `std`(name,email,marks)values(?,?,?)";
		int st = template.update(sql, args);
		if (st > 0) {
			return true;
		} else {
			return false;
		}
	}

	public List<Student> findAllStd() {
		String sql = "select * from std";
		return template.query(sql, new RowMapper<Student>() {

			@Override
			public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
				return new Student(rs.getInt("id"), rs.getString("name"), rs.getString("email"), rs.getInt("marks"));
			}

		});

	}

	public void updateStudent(Student std) {
		Object[] args = { std.getName(), std.getEmail(), std.getMarks(), std.getId() };
		String sql = "update `std` set name=?,email=?,marks=? where id=?";
		template.update(sql, args);
	}

	public void deleteStudent(int id) {
		String sql = "delete from std where id =?";
		Object[] args = { id };
		template.update(sql, args);
	}

}
