package com.example.pkdmsphase4;

import jakarta.persistence.*;

/**
 * Represents a Pokémon entity stored in the database.
 * <p>
 * Each Pokémon has a unique dex number, name, region, types, description,
 * and an evolution flag. This class maps to the "Pokémon" table in MySQL.
 * </p>
 */
@Entity
@Table(name = "pokemon")
public class Pokemon {

    /** Primary key: unique Pokédex number of the Pokémon */
    @Id
    @Column(name = "dex_number")
    private int dexNumber;

    /** Name of the Pokémon */
    private String name;

    /** Region where the Pokémon originates */
    private String region;

    /** Primary type of the Pokémon (e.g., Fire, Water) */
    private String type1;

    /** Secondary type of the Pokémon (optional) */
    private String type2;

    /** Description or Pokédex entry for the Pokémon */
    private String description;

    /** Indicates if the Pokémon can evolve */
    @Column(name = "can_evolve")
    private boolean canEvolve;

    /**
     * Default no-args constructor required by JPA.
     */
    public Pokemon() {}

    /**
     * Constructs a new Pokémon with all fields initialized.
     *
     * @param dexNumber  unique Pokédex number
     * @param name       name of the Pokémon
     * @param region     region of origin
     * @param type1      primary type
     * @param type2      secondary type (optional)
     * @param description description or Pokédex entry
     * @param canEvolve  true if the Pokémon can evolve
     */
    public Pokemon(int dexNumber, String name, String region, String type1, String type2, String description, boolean canEvolve) {
        this.dexNumber = dexNumber;
        this.name = name;
        this.region = region;
        this.type1 = type1;
        this.type2 = type2;
        this.description = description;
        this.canEvolve = canEvolve;
    }

    // --- Getters and Setters ---

    /**
     * Gets the Pokédex number.
     *
     * @return the dex number
     */
    public int getDexNumber() { return dexNumber; }

    /**
     * Sets the Pokédex number.
     *
     * @param dexNumber unique dex number
     */
    public void setDexNumber(int dexNumber) { this.dexNumber = dexNumber; }

    /**
     * Gets the Pokémon's name.
     *
     * @return the name
     */
    public String getName() { return name; }

    /**
     * Sets the Pokémon's name.
     *
     * @param name the name
     */
    public void setName(String name) { this.name = name; }

    /**
     * Gets the region of origin.
     *
     * @return the region
     */
    public String getRegion() { return region; }

    /**
     * Sets the region of origin.
     *
     * @param region the region
     */
    public void setRegion(String region) { this.region = region; }

    /**
     * Gets the primary type.
     *
     * @return the primary type
     */
    public String getType1() { return type1; }

    /**
     * Sets the primary type.
     *
     * @param type1 primary type
     */
    public void setType1(String type1) { this.type1 = type1; }

    /**
     * Gets the secondary type.
     *
     * @return the secondary type, or null if none
     */
    public String getType2() { return type2; }

    /**
     * Sets the secondary type.
     *
     * @param type2 secondary type
     */
    public void setType2(String type2) { this.type2 = type2; }

    /**
     * Gets the Pokémon description.
     *
     * @return description or Pokédex entry
     */
    public String getDescription() { return description; }

    /**
     * Sets the Pokémon description.
     *
     * @param description description or Pokédex entry
     */
    public void setDescription(String description) { this.description = description; }

    /**
     * Checks if the Pokémon can evolve.
     *
     * @return true if it can evolve
     */
    public boolean isCanEvolve() { return canEvolve; }

    /**
     * Sets whether the Pokémon can evolve.
     *
     * @param canEvolve true if it can evolve
     */
    public void setCanEvolve(boolean canEvolve) { this.canEvolve = canEvolve; }
}
