package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Student;
import com.example.demo.Repository.StudentRepositoy;

@RestController
@RequestMapping("/api/pavan")
public class StudentController {
	@Autowired
	private StudentRepositoy studenrepo;
	
	 @GetMapping("/save")
	    public ResponseEntity<String> getSaveInfo() {
	        return ResponseEntity.ok("Please use POST to submit student data.");
	    }
		/*
		 * @PostMapping("/save") public ResponseEntity<String> adduser(@ModelAttribute
		 * Student stu){ studenrepo.save(stu); return
		 * ResponseEntity.ok("Data saved successfully"); }
		 */
	 @PostMapping("/save")
	    public String saveStudent(@ModelAttribute Student student) {
		 studenrepo.save(student);
	        return "Student saved successfully!";
	    }

}
