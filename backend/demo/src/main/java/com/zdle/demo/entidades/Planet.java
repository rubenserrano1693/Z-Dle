package com.zdle.demo.entidades;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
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

public class Planet {
    @Id
    private long id;
    private String name;
    private String isDestroyed;
    private String description;
    private String image;
    private Object deletedAt;
    private List<Character> characters;

}
