package com.demo.student_api;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {

	public StudentController(StudentReposistory studentReposistory) {
		super();
		this.studentReposistory = studentReposistory;
	}

	private final StudentReposistory studentReposistory;
	
	@PostMapping
	public Student add(@RequestBody Student student) {
		return studentReposistory.save(student);
	}
	
	@GetMapping
	public List<Student> getAll(){
		return studentReposistory.findAll();
	}
	
	@GetMapping("/{id}")
	public Student getById(@PathVariable Long id) {
		return studentReposistory.findById(id).orElseThrow(() -> new RuntimeException("Student is not found:"+id));
	}
	
	@PutMapping("/{id}")
	public Student update(@PathVariable Long id,@RequestBody Student updated) {
		Student student = studentReposistory.findById(id).orElseThrow(() -> new RuntimeException("Student Not Found"+id));
		student.setName(updated.getName());
		student.setEmail(updated.getEmail());
		return studentReposistory.save(student);
	
	}
	
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
    studentReposistory.deleteById(id);
	}
}