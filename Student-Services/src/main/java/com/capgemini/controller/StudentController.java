package com.capgemini.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.capgemini.model.entity.Student;
import com.capgemini.model.feignclients.StudentResponse;
import com.capgemini.model.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // ✅ Save single student
    @PostMapping
    public Student saveStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    // ✅ Save multiple students
    @PostMapping("/bulk")
    public List<Student> saveStudents(@RequestBody List<Student> students) {
        return studentService.saveStudents(students);
    }

    // ✅ Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // ✅ Get student by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Integer id) {
        return studentService.getStudentById(id);
    }

    // ✅ 🔥 IMPORTANT: Student + Project (Feign)
    @GetMapping("/{id}/with-project")
    public StudentResponse getStudentWithProject(@PathVariable Integer id) {
        return studentService.getStudentWithProject(id);
    }

    // ✅ Delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        studentService.deleteStudent(id);
        return "Student deleted successfully with id: " + id;
    }
}