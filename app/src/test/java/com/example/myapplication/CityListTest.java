package com.example.myapplication;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.example.myapplication.City;
import com.example.myapplication.CityList;


public class CityListTest {
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    public void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.countCities());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.countCities());
        assertTrue(cityList.getCities().contains(city));
    }


    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City duplicate = new City("Edmonton", "Alberta");
        assertThrows(IllegalArgumentException.class, () -> cityList.add(duplicate));
    }

    @Test
    void testGetCities() {
        CityList cityList = mockCityList();
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        City city = new City("Charlottetown","Prince Edward Island");
        cityList.add(city);
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0,mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    void testHasCity() {
        CityList cityList = mockCityList();
        assertTrue(cityList.hasCity(new City("Edmonton", "Alberta")));
        assertFalse(cityList.hasCity(new City("Calgary", "Alberta")));
    }

    @Test
    void testDelete() {
        CityList cityList = mockCityList();
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);

        cityList.delete(new City("Regina", "Saskatchewan"));

        assertFalse(cityList.hasCity(city));
        assertEquals(1, cityList.countCities());
    }

    @Test
    void testDeleteException() {
        CityList cityList = mockCityList();
        City city = new City("Calgary", "Alberta");

        assertThrows(IllegalArgumentException.class, () -> cityList.delete(city));
    }

    @Test
    void testCountCities() {
        CityList cityList = new CityList();
        assertEquals(0, cityList.countCities());

        cityList.add(new City("Edmonton", "Alberta"));
        cityList.add(new City("Regina", "Saskatchewan"));
        assertEquals(2, cityList.countCities());
    }

    @Test
    void testCityEqualsAndHashCode() {
        City one = new City("Calgary", "Alberta");
        City two = new City("Calgary", "Alberta");

        assertEquals(one, two);
        assertEquals(one.hashCode(), two.hashCode());
    }

    @Test
    void testGetCitiesReturnsCopy() {
        CityList cityList = mockCityList();

        cityList.getCities().clear();

        assertEquals(1, cityList.countCities());
    }

    @Test
    void testNullCityRejected() {
        CityList cityList = new CityList();

        assertThrows(NullPointerException.class, () -> cityList.add(null));
        assertThrows(NullPointerException.class, () -> cityList.hasCity(null));
        assertThrows(NullPointerException.class, () -> cityList.delete(null));
        assertThrows(NullPointerException.class, () -> new City(null, "AB"));
        assertThrows(NullPointerException.class, () -> new City("Edmonton", null));
    }

}
