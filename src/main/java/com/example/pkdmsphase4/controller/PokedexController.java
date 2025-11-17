package com.example.pkdmsphase4.controller;

import com.example.pkdmsphase4.Pokemon;
import com.example.pkdmsphase4.PokedexService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Random;

/**
 * Controller responsible for handling all web requests related to the Pokémon
 * management system (Pokedex). Provides endpoints for displaying, adding,
 * updating, deleting, and randomly selecting Pokémon.
 */
@Controller
@RequestMapping("/pokedex")
public class PokedexController {

    private final PokedexService service;

    /**
     * Constructs a new controller using the provided {@link PokedexService}.
     *
     * @param service the service layer responsible for Pokémon operations
     */
    public PokedexController(PokedexService service) {
        this.service = service;
    }

    // === Main Menu ===

    /**
     * Displays the main index page of the application.
     *
     * @return the {@code index.html} view
     */
    @GetMapping("/index")
    public String index() {
        return "index";
    }

    // === Display All ===

    /**
     * Shows a list of all Pokémon stored in the system.
     *
     * @param model the model to pass Pokémon data to the view
     * @return the {@code display.html} view
     */
    @GetMapping("/display")
    public String displayAll(Model model) {
        model.addAttribute("pokemons", service.getAllPokemon());
        return "display";
    }

    // === Add Pokémon ===

    /**
     * Displays the add Pokémon form.
     *
     * @param model the model containing a new Pokémon object and type list
     * @return the {@code add.html} view
     */
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("pokemon", new Pokemon());
        model.addAttribute("types", List.of(
                "Fire","Water","Grass","Electric","Psychic","Ice","Dragon","Dark","Fairy","Normal",
                "Fighting","Flying","Poison","Ground","Rock","Bug","Ghost","Steel"
        ));
        return "add";
    }

    /**
     * Processes form submission for adding a new Pokémon.
     *
     * @param pokemon the Pokémon submitted from the form
     * @param model   the model used to pass messages and type lists
     * @return the {@code add.html} view (form redisplayed)
     */
    @PostMapping("/add")
    public String addPokemon(@ModelAttribute Pokemon pokemon, Model model) {
        boolean success = service.addPokemon(pokemon);
        if (success) {
            model.addAttribute("message", pokemon.getName() + " added successfully!");
        } else {
            model.addAttribute("message", "Failed to add " + pokemon.getName() + ". Check console for details.");
        }

        model.addAttribute("types", List.of(
                "Fire","Water","Grass","Electric","Psychic","Ice","Dragon","Dark","Fairy","Normal",
                "Fighting","Flying","Poison","Ground","Rock","Bug","Ghost","Steel"
        ));

        return "add";
    }

    // === Delete Pokémon ===

    /**
     * Displays the page that lists all Pokémon available to delete.
     *
     * @param model the model containing all Pokémon
     * @return the {@code delete.html} view
     */
    @GetMapping("/delete")
    public String showDelete(Model model) {
        model.addAttribute("pokemons", service.getAllPokemon());
        return "delete";
    }

    /**
     * Processes a deletion request for a Pokémon by its Pokédex number.
     *
     * @param dexNumber the Pokédex number of the Pokémon to delete
     * @param model     the model containing status messages and Pokémon list
     * @return the {@code delete.html} view
     */
    @PostMapping("/delete/{dexNumber}")
    public String deletePokemon(@PathVariable int dexNumber, Model model) {
        boolean success = service.deletePokemonByDexNumber(dexNumber);
        if (success) {
            model.addAttribute("message", "Pokémon released successfully!");
        } else {
            model.addAttribute("message", "Failed to delete Pokémon. Check console for details.");
        }

        model.addAttribute("pokemons", service.getAllPokemon());
        return "delete";
    }

    // === Update Pokémon ===

    /**
     * Displays a page letting the user choose which Pokémon to update.
     *
     * @param model the model containing all Pokémon
     * @return the {@code update.html} view
     */
    @GetMapping("/update")
    public String showUpdate(Model model) {
        model.addAttribute("pokemons", service.getAllPokemon());
        return "update";
    }

    /**
     * Loads a specific Pokémon into the update form.
     *
     * @param dexNumber the Pokédex number of the Pokémon to update
     * @param model     the model containing Pokémon data and type list
     * @return the {@code add.html} view reused for editing
     */
    @GetMapping("/update/select/{dexNumber}")
    public String selectUpdate(@PathVariable int dexNumber, Model model) {
        Pokemon pokemon = service.getPokemonByDexNumber(dexNumber);

        if (pokemon == null) {
            model.addAttribute("message", "Pokémon not found!");
            model.addAttribute("pokemons", service.getAllPokemon());
            return "update";
        }

        model.addAttribute("pokemon", pokemon);
        model.addAttribute("types", List.of(
                "Fire","Water","Grass","Electric","Psychic","Ice","Dragon","Dark","Fairy","Normal",
                "Fighting","Flying","Poison","Ground","Rock","Bug","Ghost","Steel"
        ));

        return "add";
    }

    /**
     * Processes the update form and saves changes to the selected Pokémon.
     *
     * @param pokemon the modified Pokémon
     * @param model   the model containing messages and type lists
     * @return the {@code add.html} view
     */
    @PostMapping("/update")
    public String updatePokemon(@ModelAttribute Pokemon pokemon, Model model) {
        boolean success = service.updatePokemon(pokemon);

        if (success) {
            model.addAttribute("message", pokemon.getName() + " updated successfully!");
        } else {
            model.addAttribute("message", "Failed to update " + pokemon.getName() + ". Check console for details.");
        }

        model.addAttribute("types", List.of(
                "Fire","Water","Grass","Electric","Psychic","Ice","Dragon","Dark","Fairy","Normal",
                "Fighting","Flying","Poison","Ground","Rock","Bug","Ghost","Steel"
        ));

        return "add";
    }

    // === Custom Feature — "Who's That Pokémon?" ===

    /**
     * Selects a random Pokémon and shows how many other Pokémon share its type.
     *
     * @param model the model containing the random Pokémon and type count
     * @return the {@code custom.html} view
     */
    @GetMapping("/custom")
    public String showRandomPokemon(Model model) {
        List<Pokemon> all = service.getAllPokemon();

        if (all.isEmpty()) {
            model.addAttribute("pokemon", null);
            model.addAttribute("message", "No Pokémon found!");
        } else {
            Random r = new Random();
            Pokemon random = all.get(r.nextInt(all.size()));

            long countSameType = all.stream()
                    .filter(p -> p.getType1().equalsIgnoreCase(random.getType1())
                            || (p.getType2() != null && p.getType2().equalsIgnoreCase(random.getType1())))
                    .count();

            model.addAttribute("pokemon", random);
            model.addAttribute("message",
                    "You have " + countSameType + " Pokémon of this type! Gotta Catch 'Em All!");
        }

        return "custom";
    }
}
