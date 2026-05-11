package com.zdle.demo.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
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
@Table(name = "planets")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Planet {
    @Id
    private Long id;
    private String name;
    private String isDestroyed;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String image;

    @OneToMany(mappedBy = "originPlanet")
    private List<Characters> characters;

}
