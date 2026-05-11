package com.zdle.demo.entidades;

import java.util.List;

import org.apache.tomcat.websocket.Transformation;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "character")
public class Character {

    @Id
    private long id;

    private String name;

    private String ki;

    private String maxKi;

    private String race;

    private String gender;

    private String description;

    private String image;

    private String affiliation;

    private Object deletedAt;

    @ManyToOne
    private Planet originPlanet;

    private List<Transformation> transformations;

}
