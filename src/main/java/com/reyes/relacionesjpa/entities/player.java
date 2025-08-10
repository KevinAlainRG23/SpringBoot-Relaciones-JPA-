package com.reyes.relacionesjpa.entities;

import jakarta.persistence.*;

@Entity
@Table(name="jugador")

public class player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
 private long id;


 @Column(name="nombe")
 private String name;

 private String lastname;
 private Integer age;
 private String position;

@ManyToOne(targetEntity = Club.class)
 private Club club;


}
