package com.pluralsight;

public abstract class Kart implements Valuable {

    //create properties that describes a kart
    private String name;
    private double basePrice;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }
}
