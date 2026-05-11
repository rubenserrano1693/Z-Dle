package com.zdle.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zdle.demo.services.CharacterService;
import com.zdle.demo.entities.Characters;

import io.swagger.v3.oas.annotations.tags.Tag;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/personajes")
@Tag(name = "Personajes", description = "Endpoints for managing characters")
public class CharactersController {

    @Autowired
    private CharacterService characterService;

    @GetMapping("/all")
    public Mono<ResponseEntity<?>> getAllCharacters() {
        return characterService.getAllCharacters()
                .map(items -> {
                    if (items.isEmpty()) {
                        return ResponseEntity.noContent().build();
                    }
                    return ResponseEntity.ok(items);
                })
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Characters> getCharacter(@PathVariable Long id) {
        Characters character = characterService.getCharacter(id);
        if (character == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(character);
        }
    }

}
