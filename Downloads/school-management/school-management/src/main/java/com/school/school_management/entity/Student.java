package com.school.school_management.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private Role role;

    private String name;
    private String email;
    private String password;

    public Student() {
        // leave empty — role will be set automatically in @PrePersist
    }

    public Student(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = Role.STUDENT; // also set here for safety
    }

    /**
     * This will be called automatically before Hibernate inserts a new row.
     * If role is still null, it sets it to STUDENT by default.
     */
    @PrePersist
    public void prePersist() {
        if (this.role == null) {
            this.role = Role.STUDENT;
        }
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}


