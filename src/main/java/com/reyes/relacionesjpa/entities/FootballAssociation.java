package com.reyes.relacionesjpa.entities;

import jakarta.persistence.*;

import java.util.List;

@Entity

public class FootballAssociation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private String country;
    private String president;

    @OneToMany(targetEntity = Club.class,fetch = FetchType.LAZY, mappedBy = "footballassociation")
private List<Club> clubs;



}



