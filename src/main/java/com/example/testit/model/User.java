package com.example.testit.model;

import jakarta.persistence.*;

import com.example.testit.model.Role;




@Entity
@Table(name = "users")
public class User {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id")
    private User manager;

    public User() {}

    public User(String username) {
        this.username = username;
    }


    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }
    public User(String username, String password, Role role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }



    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() { return id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public User getManager() { return manager; }
    public void setManager(User manager) { this.manager = manager; }
}
