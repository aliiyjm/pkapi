package com.example.demo.controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Pokemon;
import com.example.demo.service.PokemonService;

@RestController
@RequestMapping("/api/pokemon")
public class PokemonController {

    private final PokemonService pokemonService;

    public PokemonController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    // GET lista de pokemon
    @GetMapping
    public List<Pokemon> obtenerPokemons() {
        return pokemonService.obtenerPokemons();
    }

    // GET pokemon por id
    @GetMapping("/{id}")
    public ResponseEntity<Pokemon> obtenerPokemon(@PathVariable int id) {
        return pokemonService.obtenerPokemonPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
