package com.reyes.relacionesjpa.entities;


import jakarta.persistence.*;

@Entity
@Table(name="entrenador")
public class Coach {

    @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

private String name;
private String lastname;
private String nationality;
private Integer age;




}
