package com.example.day.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.classwork1.Models.UserDetails;
import com.example.day.Models.Student;
import com.example.day.Repository.StudentRepository;

import jakarta.validation.Valid;


@Controller
public class StudentController {
	@GetMapping("/form")
	public String form() {
		return "form";
	}
	
	@Autowired
	private StudentRepository Stu;
	
	@PostMapping("/save-form")
	public String saveform(Student studentdata, BindingResult result, Model model){
        if (result.hasErrors()) {
            return "form";
        }
		Stu.save(studentdata);
		return "form";
	}
	
	@GetMapping("/all")
    public String getAllProducts(Model model) {
        List<Student> student = Stu.findAll();
        
        model.addAttribute("student", student);
        return "list";
    }
	
	@GetMapping("/update/{id}")
	public String update(@PathVariable Integer id,Model model ) {
		Optional<Student> student = Stu.findById(id);
		if(student.isPresent()) {
			model.addAttribute("student", student.get());
			return "update";
		}
		return "redirect:/all";
	}
	
	@PostMapping("/update/{id}")
	public String update1(@PathVariable Integer id,Student studentData,Model model ) {
		Optional<Student> student = Stu.findById(id);
		if(student.isPresent()) {
			Student stu = student.get();
			stu.setName(studentData.getName());
			stu.setMail(studentData.getMail());
			Stu.save(stu);
		}
		return "redirect:/all";
	}
	
	@GetMapping("/delete/{id}")
	public String delete(@PathVariable Integer id,Model model) {
		Optional<Student> student = Stu.findById(id);
		if(student.isPresent()) {
			model.addAttribute("student", student.get());
			return "delete";
		}
		return "redirect:/all";
	}
	
	@PostMapping("/delete/{id}")
	public String delete1(@PathVariable Integer id) {
		Stu.deleteById(id);
		return "redirect:/all";
	}
}
