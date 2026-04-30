package org.example;

public class Main {
    public static void main(String[] args) {
        Car myCar=new Car("Mazda","Black","Silvery");
        myCar.hook();
        myCar.tires();

        ElectricCar electricCar=new ElectricCar("Toyota","NavyBlue","Black","Acid powered battery");
        electricCar.siren();
    }
}