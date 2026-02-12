package com.example.myapplication;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Maintains a collection of {@link City} objects.
 */
public class CityList {
    private final List<City> cities = new ArrayList<>();

    /**
     * Creates an empty city list.
     */
    public CityList() {
    }

    /**
     * This adds a city to the list if the city does not already exist
     *
     * @param city This is a candidate city to add
     */
    public void add(City city){
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * Returns whether a city already exists in the list.
     *
     * @param city the city to look up
     * @return true if the city is present
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Deletes a city from the list.
     *
     * @param city the city to delete
     * @throws IllegalArgumentException when the city is not in the list
     */
    public void delete(City city) {
        if (!cities.remove(city)) {
            throw new IllegalArgumentException();
        }
    }

    /**
     * Counts how many cities are currently in the list.
     *
     * @return total number of cities
     */
    public int countCities() {
        return cities.size();
    }

    /**
     * Gets the city list sorted alphabetically by city name.
     *
     * @return sorted city list
     */
    public List<City> getCities() {
        List<City> list = new ArrayList<>(cities);
        Collections.sort(list);
        return list;
    }

}
