package com.zdle.demo.entities;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonValue;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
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
@Table(name = "characters")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Characters {

    @Id
    private Long id;
    private String name;
    private String ki;
    private String maxKi;
    private String race;
    private String gender;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String image;

    @Enumerated(EnumType.STRING)
    private Affiliation affiliation;

    private LocalDateTime deletedAt;

    @ManyToOne
    @JoinColumn(name = "planet_id")
    private Planet originPlanet;

    @Transient
    private List<Transformation> transformations;

    public enum Affiliation {
        Z_FIGHTER("Z Fighter"),
        RED_RIBBON_ARMY("Red Ribbon Army"),
        NAMEKIAN_WARRIOR("Namekian Warrior"),
        FREELANCER("Freelancer"),
        ARMY_OF_FRIEZA("Army of Frieza"),
        PRIDE_TROOPERS("Pride Troopers"),
        ASSISTANT_OF_VERMOUD("Assistant of Vermoud"),
        ASSISTANT_OF_BEERUS("Assistant of Beerus"),
        VILLAIN("Villain"),
        OTHER("Other");

        private final String value;

        Affiliation(String value) {
            this.value = value;
        }

        @JsonValue // Esto hace que Jackson use el String ("Z Fighter") en lugar del nombre del
                   // Enum (Z_FIGHTER)
        public String getValue() {
            return value;
        }

        @JsonCreator
        public static Affiliation forValue(String value) {
            if (value == null || value.isEmpty() || value.equals("--"))
                return OTHER;

            for (Affiliation a : Affiliation.values()) {
                if (a.value.equalsIgnoreCase(value))
                    return a;
            }
            return OTHER;
        }
    }

}
