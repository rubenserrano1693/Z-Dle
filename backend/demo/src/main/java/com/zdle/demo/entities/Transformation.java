package com.zdle.demo.entities;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonInclude;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "transformations")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Transformation {

    @Id
    private Long id;
    private String name;
    private String image;
    private String ki;
    private LocalDateTime deletedAt;

}
