package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.model.Pokemon;

@Service
public class PokemonService {

    private List<Pokemon> pokemons = new ArrayList<>();

    public PokemonService() {
        pokemons.add(new Pokemon(1, "Gengar", "Fantasma/Veneno", 60));
        pokemons.add(new Pokemon(2, "Greninja", "Agua/Siniestro", 59));
        pokemons.add(new Pokemon(3, "Mew", "Psiquico", 61));
        pokemons.add(new Pokemon(4, "Metagross", "Acero/Psiquico", 64));
    }

    public List<Pokemon> obtenerPokemons() {
        return pokemons;
    }

    public Optional<Pokemon> obtenerPokemonPorId(int id) {

        for (Pokemon p : pokemons) {
            if (p.getId() == id) {
                return Optional.of(p);
            }
        }

        return Optional.empty();
    }
}
