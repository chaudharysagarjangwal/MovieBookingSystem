package com.example.MovieBookingApplication.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Entity
@Data
@Table(name = "movies")
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String description;
    private String genre;
    private Integer duration;
    private Date releaseDate;
    private String language;
    @OneToMany(mappedBy = "movie", fetch=FetchType.LAZY)
    private List<Show> show;

}
