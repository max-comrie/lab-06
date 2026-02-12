package com.example.myapplication;

import java.util.Objects;

/**
 * Represents a city and province pair.
 */
public class City implements Comparable<City> {
    private String city;

    private String province;

    /**
     * Creates a city instance.
     *
     * @param city the city name
     * @param province the province name
     */
    public City(String city, String province) {
        this.city = Objects.requireNonNull(city, "city must not be null");
        this.province = Objects.requireNonNull(province, "province must not be null");
    }

    /**
     * Gets the city name.
     *
     * @return the city name
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the city name.
     *
     * @param city the new city name
     */
    public void setCity(String city) {
        this.city = Objects.requireNonNull(city, "city must not be null");
    }

    /**
     * Gets the province name.
     *
     * @return the province name
     */
    public String getProvince() {
        return province;
    }

    /**
     * Sets the province name.
     *
     * @param province the new province name
     */
    public void setProvince(String province) {
        this.province = Objects.requireNonNull(province, "province must not be null");
    }

    /**
     * Compares cities alphabetically by city name.
     *
     * @param other the city to compare against
     * @return negative, zero, or positive based on ordering
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.city);
    }

    /**
     * Checks value equality using city and province.
     *
     * @param object the object to compare
     * @return true when both city and province match
     */
    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof City)) {
            return false;
        }
        City other = (City) object;
        return Objects.equals(city, other.city) && Objects.equals(province, other.province);
    }

    /**
     * Generates a hash code from city and province.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}

