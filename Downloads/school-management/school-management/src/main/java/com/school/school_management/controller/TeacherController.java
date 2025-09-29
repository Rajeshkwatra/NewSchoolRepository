package com.school.school_management.controller;

import com.school.school_management.entity.Role;
import com.school.school_management.entity.Teacher;
import com.school.school_management.service.TeacherService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    // ✅ CREATE teacher with default role
    @PostMapping
    public Teacher createTeacher(@RequestBody Teacher teacher) {
        teacher.setRole(Role.TEACHER);  // force default role
        return teacherService.saveTeacher(teacher);
    }

    // ✅ READ all
    @GetMapping
    public List<Teacher> getAllTeachers() {
        return teacherService.getAllTeachers();
    }

    // ✅ READ one
    @GetMapping("/{id}")
    public Teacher getTeacherById(@PathVariable Long id) {
        return teacherService.getTeacherById(id);
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public Teacher updateTeacher(@PathVariable Long id, @RequestBody Teacher teacherDetails) {
        Teacher existingTeacher = teacherService.getTeacherById(id);
        existingTeacher.setName(teacherDetails.getName());
        existingTeacher.setEmail(teacherDetails.getEmail());
        existingTeacher.setPassword(teacherDetails.getPassword());
        // keep role as is (no change)
        return teacherService.saveTeacher(existingTeacher);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public String deleteTeacher(@PathVariable Long id) {
        teacherService.deleteTeacher(id);
        return "Teacher deleted";
    }
}
