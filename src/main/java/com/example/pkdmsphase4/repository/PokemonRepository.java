package com.example.pkdmsphase4.repository;

import com.example.pkdmsphase4.Pokemon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for performing CRUD operations on {@link Pokemon} entities.
 * <p>
 * Extends {@link JpaRepository} to provide standard persistence methods such as
 * save, findAll, deleteById, etc. Additional custom finder methods are declared
 * to support searching by dex number and name.
 */
@Repository
public interface PokemonRepository extends JpaRepository<Pokemon, Integer> {

    /**
     * Finds a Pokémon using its Pokédex number.
     *
     * @param dexNumber the Pokédex ID (primary key)
     * @return the matching {@link Pokemon}, or {@code null} if not found
     */
    Pokemon findByDexNumber(int dexNumber);

    /**
     * Searches for Pokémon by name, ignoring upper/lowercase differences.
     *
     * @param name the Pokémon name to search for
     * @return a list of matching {@link Pokemon} objects (possibly empty)
     */
    List<Pokemon> findByNameIgnoreCase(String name);
}
