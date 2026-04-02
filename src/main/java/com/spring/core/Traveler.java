package com.spring.core;

public class Traveler {
// creer une instance de la classe & Fournit une référence à l'interface
    private Vehicle vehicle;

    //Constructor

    public Traveler(Vehicle vehicle){
            this.vehicle = vehicle;
    }

    //Methode de la class
    public void startJourney(){
        this.vehicle.move();
    }
}
