package com.zdle.demo.services;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.zdle.demo.entities.Characters;
import com.zdle.demo.entities.DTO.DragonBallResponseDTO;

import reactor.core.publisher.Mono;

@Service
public class CharacterService {

    @Autowired
    private WebClient charactersRepository;

    public Mono<List<Characters>> getAllCharacters() {
        return charactersRepository.get()
                .uri("/characters")
                .retrieve()
                .bodyToMono(DragonBallResponseDTO.class)
                .map(DragonBallResponseDTO::getItems);
    }

    public @Nullable Characters getCharacter(Long id) {
        try {
            return charactersRepository.get()
                    .uri("/characters/{id}", id)
                    .retrieve()
                    .bodyToMono(Characters.class)
                    .block();
        } catch (WebClientResponseException.NotFound ex) {
            return null;
        }
    }

}
