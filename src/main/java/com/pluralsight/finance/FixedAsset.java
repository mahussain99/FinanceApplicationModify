package com.pluralsight.finance;

public  abstract class FixedAsset implements Valuable {

    private String name;
    private double value;

    public FixedAsset(String name, double value) {
        this.name = name;
        this.value = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }



    public abstract double getValue();
}
