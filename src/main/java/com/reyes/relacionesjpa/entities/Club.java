package com.reyes.relacionesjpa.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity


public class Club {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long id;
    private String name;

    @OneToOne(targetEntity = Coach.class, cascade = CascadeType.PERSIST)
    private Coach coach;


@OneToMany(targetEntity = player.class,fetch = FetchType.LAZY, mappedBy = "club")
    private List<player>Players;


@ManyToOne(targetEntity = FootballAssociation.class)
private FootballAssociation footballassociation;


@ManyToMany(targetEntity = FootballCompetition.class, fetch = FetchType.LAZY)
private List<FootballCompetition> footballcompetitions;
}
