package com.school.school_management.controller;

import com.school.school_management.entity.Role;
import com.school.school_management.entity.Student;
import com.school.school_management.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // ✅ CREATE student with default role
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        student.setRole(Role.STUDENT);  // force default role
        return studentService.saveStudent(student);
    }

    // ✅ READ all
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // ✅ READ one
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        Student existingStudent = studentService.getStudentById(id);
        existingStudent.setName(studentDetails.getName());
        existingStudent.setEmail(studentDetails.getEmail());
        existingStudent.setPassword(studentDetails.getPassword());
        // keep role as is (no change)
        return studentService.saveStudent(existingStudent);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Student deleted";
    }
}
