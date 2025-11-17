package com.example.pkdmsphase4;

import com.example.pkdmsphase4.repository.PokemonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer for managing Pokémon data in the Pokedex system.
 * <p>
 * This class acts as an intermediary between the controller layer and the
 * {@link PokemonRepository}. It provides high-level CRUD operations such as
 * adding, updating, deleting, and retrieving Pokémon from the database.
 * </p>
 */
@Service
public class PokedexService {

    private final PokemonRepository repository;

    /**
     * Constructs a new {@code PokedexService} with an injected repository.
     *
     * @param repository the Pokémon repository used for data persistence
     */
    public PokedexService(PokemonRepository repository) {
        this.repository = repository;
    }

    /**
     * Retrieves all Pokémon entries stored in the database.
     *
     * @return a list of all Pokémon
     */
    public List<Pokemon> getAllPokemon() {
        return repository.findAll();
    }

    /**
     * Adds a new Pokémon to the database.
     *
     * @param pokemon the Pokémon to be added
     * @return {@code true} if the Pokémon was successfully saved,
     *         {@code false} if an exception occurred
     */
    public boolean addPokemon(Pokemon pokemon) {
        try {
            System.out.println("Adding Pokémon: " + pokemon.getDexNumber() + " - " + pokemon.getName());
            repository.save(pokemon);
            return true;
        } catch (Exception e) {
            System.err.println("Error adding Pokémon: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Updates an existing Pokémon in the database.
     *
     * @param pokemon the Pokémon with updated information
     * @return {@code true} if the update was successful,
     *         {@code false} otherwise
     */
    public boolean updatePokemon(Pokemon pokemon) {
        try {
            System.out.println("Updating Pokémon: " + pokemon.getDexNumber() + " - " + pokemon.getName());
            repository.save(pokemon);
            return true;
        } catch (Exception e) {
            System.err.println("Error updating Pokémon: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Deletes a Pokémon based on its dex number.
     *
     * @param dexNumber the unique Pokédex number of the Pokémon to delete
     * @return {@code true} if the Pokémon was found and deleted,
     *         {@code false} if not found or an error occurred
     */
    public boolean deletePokemonByDexNumber(int dexNumber) {
        try {
            Pokemon existing = repository.findByDexNumber(dexNumber);
            if (existing != null) {
                repository.delete(existing);
                System.out.println("Deleted Pokémon: " + dexNumber);
                return true;
            } else {
                System.out.println("Pokémon not found: " + dexNumber);
                return false;
            }
        } catch (Exception e) {
            System.err.println("Error deleting Pokémon: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Retrieves a Pokémon using its dex number.
     *
     * @param dexNumber the unique Pokédex number
     * @return the matching Pokémon, or {@code null} if not found
     */
    public Pokemon getPokemonByDexNumber(int dexNumber) {
        return repository.findByDexNumber(dexNumber);
    }

    /**
     * Searches for Pokémon by their name (case-insensitive).
     *
     * @param name the Pokémon name to search for
     * @return a list of Pokémon whose names match the given search term
     */
    public List<Pokemon> searchPokemon(String name) {
        return repository.findByNameIgnoreCase(name);
    }
}
