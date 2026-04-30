package org.example;

public class Car  extends Vehicle{
    String colour;
    String tireColour;

    public Car(String brand, String colour,String tireColour) {
        super(brand);
        this.colour=colour;
        this.tireColour=tireColour;
    }

    //this is runtime polymorphism ( method overriding )
    @Override
    public void hook(){
        System.out.println("My car colour is "+colour+ " and of brand "+brand);
    }

    @Override
    public void tires(){
        System.out.println("My car tire are "+tireColour);
    }
}
