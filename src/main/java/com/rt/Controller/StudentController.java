package com.rt.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.rt.entity.Student;
import com.rt.service.StudentService;

@Controller
@RequestMapping("/student")
public class StudentController {
	@Autowired
	StudentService studentService;

	@GetMapping("/studnet_registration")
	public String registerForm() {
		return "register";
	}

	@PostMapping("/registerStd")
	public String addStudnet(@ModelAttribute Student std) {
		boolean isAdded = studentService.addStudnet(std);
		if (isAdded) {
			return "success";
		} else {
			return "redirect:/student/studnet_registration";
		}
	}

	@GetMapping("/get-all-std")
	public String findAllStd(Model model) {
		List<Student> std = studentService.findAllStd();
		model.addAttribute("std", std);
		return "all";
	}

	@PostMapping("/update-std")
	public void updateStudent(@ModelAttribute Student std) {
		studentService.updateStudent(std);
	}

	@GetMapping("/updateForm")
	public String ShowUpdateForm() {
		return "update";
	}

	@GetMapping("/deleteForm")
	public String showDeleetForm() {
		return "delete";
	}

	@PostMapping("/delete-std")
	public void deleteStudent(@RequestParam int id) {
		studentService.deleteStudent(id);
	}
}
