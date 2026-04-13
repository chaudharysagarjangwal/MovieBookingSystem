package com.example.MovieBookingApplication.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Entity
@Data
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(I)
    private Long id;
    private String username;
    private String password;
    @ElementCollection
    //private Set<roles> role;
    private String email;

}
