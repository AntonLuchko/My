package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class Users {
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    @Column(name = "name",columnDefinition = "NVARCHAR(MAX)", nullable = false)
    private String name;


    @Column(name = "password",columnDefinition = "NVARCHAR(MAX)", nullable = false)
    private String password;


    @Column(name = "Email",columnDefinition = "NVARCHAR(100)",nullable = false)
    private String email;


}
