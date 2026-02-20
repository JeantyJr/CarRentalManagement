package org.example;

public class Car {

    private String plateNumber;
    private String brand;
    private int year;
    boolean available;



    public Car(String plateNumber, String brand, int year, boolean available) {
        this.plateNumber = plateNumber;
        this.brand = brand;
        this.year = year;
        this.available = available;
    }


    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
