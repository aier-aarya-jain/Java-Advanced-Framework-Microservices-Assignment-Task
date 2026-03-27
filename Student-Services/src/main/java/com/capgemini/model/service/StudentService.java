package com.capgemini.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.model.dto.ProjectDto;
import com.capgemini.model.entity.Student;
import com.capgemini.model.feignclients.ProjectFeignclient;
import com.capgemini.model.feignclients.StudentResponse;
import com.capgemini.model.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private ProjectFeignclient projectFeignclient;

    @Autowired
    private StudentRepository studentRepository;

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> saveStudents(List<Student> students) {
        return studentRepository.saveAll(students);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Integer id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    // ✅ FIXED METHOD
    public StudentResponse getStudentWithProject(Integer id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        ProjectDto project = projectFeignclient.getProjectById(student.getProjectId());

        StudentResponse studentResponse = new StudentResponse();

        studentResponse.setId(student.getId());
        studentResponse.setName(student.getName());
        studentResponse.setMailId(student.getMailId());
        studentResponse.setContactNumber(student.getContactNumber());
        studentResponse.setProject(project);

        return studentResponse;   // 🔥 THIS WAS MISSING
    }

    public void deleteStudent(Integer id) {
        studentRepository.deleteById(id);
    }
}