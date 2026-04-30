package org.example;

public class Vehicle {
    String brand;

    //class constructor
    public Vehicle(String brand){
        this.brand=brand;
    }

    //method
    public void hook(){
        System.out.println("vehicle sound");
    }

    //method
    public void tires(){
        System.out.println("tires are black");
    }
}
