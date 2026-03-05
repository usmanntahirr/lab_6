package com.example.listycity;

import java.util.Objects;

/**
 * This is a class that keeps track of a city object
 */
public class City implements Comparable<City> {

    private String city;
    private String province;

    /**
     * This is a constructor for the city class
     * @param city
     *      The name of the city
     * @param province
     *      The name of the province
     */
    public City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * This returns the city name
     * @return
     *      Returns the name of the city
     */
    String getCityName(){
        return this.city;
    }

    /**
     * This returns the province name
     * @return
     *      Returns the name of the province
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * This is used to compare two city objects for equality
     * @param o
     *      The city object to compare to
     * @return
     *      Returns true if the cities are the same, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city1 = (City) o;
        return Objects.equals(city, city1.city) &&
                Objects.equals(province, city1.province);
    }

    /**
     * This returns the hashcode of the city object
     * @return
     *      Returns the hashcode of the city object
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }

    /**
     * This is used to compare two city objects for sorting
     * @param city
     *      The city object to compare to
     * @return
     *      Returns 0 if the cities are the same, or a positive/negative integer if they are different
     */
    @Override
    public int compareTo(City city) {
        return this.city.compareTo(city.getCityName());
    }
}
