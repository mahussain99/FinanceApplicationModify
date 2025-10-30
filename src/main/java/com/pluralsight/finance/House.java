package com.pluralsight.finance;

public class  House extends FixedAsset {
    private int yearBuilt;
    private int squareFeet;
    private int bedRoom;

    public House(String name, double value, int yearBuilt, int squareFeet, int bedRoom) {
        super(name, value);
        this.yearBuilt = yearBuilt;
        this.squareFeet = squareFeet;
        this.bedRoom = bedRoom;
    }

    public int getYearBuilt() {
        return yearBuilt;
    }

    public void setYearBuilt(int yearBuilt) {
        this.yearBuilt = yearBuilt;
    }

    public int getSquareFeet() {
        return squareFeet;
    }

    public void setSquareFeet(int squareFeet) {
        this.squareFeet = squareFeet;
    }

    public int getBedRoom() {
        return bedRoom;
    }

    public void setBedRoom(int bedRoom) {
        this.bedRoom = bedRoom;
    }

    @Override
    public double getValue() {
        return 0;
    }
}
