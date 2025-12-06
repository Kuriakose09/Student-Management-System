package com.example.day.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.day.Models.Student;



	
	public interface StudentRepository extends JpaRepository<Student,Integer> {

	}
