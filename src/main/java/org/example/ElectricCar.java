package org.example;

//multilevel inheritance (electric car inherit from car and car inherit from vehicle )
public class ElectricCar extends Car {
    String electricBattery;

    public ElectricCar(String brand, String colour,String tireColour,String electricBattery) {
        super(brand, colour,tireColour);
        this.electricBattery=electricBattery;
    }
    public void siren(){
        System.out.println("Electric car uses battery");
    }
}
