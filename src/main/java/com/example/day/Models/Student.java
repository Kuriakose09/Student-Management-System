package com.example.day.Models;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


@Entity
public class Student {
	 @Id
	 @GeneratedValue(strategy = GenerationType.AUTO)
	 private Integer id;

	 @Column(length = 100)
	 private String name;

	 @Column(length = 255)
	 @Email(message = "Email address is not valid")
	 @NotBlank(message = "Email address is required")
	 private String mail;
	 
	 public Integer getId() {
	        return id;
	    }

	    public void setId(Integer id) {
	        this.id = id;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getMail() {
	        return mail;
	    }

	    public void setMail(String mail) {
	        this.mail = mail;
	    }
}
