package com.vcube.helloapp1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.helloapp1.model.Student70;
import com.vcube.helloapp1.repo.StudentRepository;

@RestController
public class StudentController {
	@Autowired
	StudentRepository studentRepository;

	@PostMapping("/insertStudent")
	Student70 insertStudent(@RequestBody Student70 student) {
		return studentRepository.save(student);
	}

	@GetMapping("stList")
	List<Student70> getStudentList(){
		
		return studentRepository.findAll();
		
	}
	
	@GetMapping ("getst/{id}")
	Student70 getStudentById(@PathVariable Integer id) {
		return studentRepository.findById(id).orElseThrow();
	}
	
	@GetMapping("getname/{name}")
	Student70 getStudentByName(@PathVariable String name) {
		return studentRepository.findByName(name);
	}
	
	@PutMapping("/updatest/{id}")
	Student70 updateStudent(@RequestBody Student70 student , @PathVariable Integer Id) {
		Student70 st=studentRepository.findById(Id).orElseThrow();
	
		st.setName(student.getName());
		st.setMarks(student.getMarks());
		
		return studentRepository.save(st);
	}
	@PatchMapping("/updatestph/{id}")
	Student70 updateStudentName(@RequestBody Student70 student ,@PathVariable Integer id){
	Student70 st=studentRepository.findById(id).orElseThrow();
	st.setPhone(student.getPhone());
	return studentRepository.save(st);
	}
	
	@DeleteMapping("getst/{id}")
	String deleteStudent(@PathVariable Integer id) {
		 studentRepository.deleteById(id);
		 return "student deleted successfully";
	}

}
