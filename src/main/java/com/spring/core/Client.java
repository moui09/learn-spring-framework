package com.spring.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Client {

    //Création d'une instance de la classe Traveler (Voyageur)

    public static void main (String[] args){
        //Création d'une instance de la classe voiture
        //Vehicle vehicle = new Car();
       // Traveler traveler = new Traveler(vehicle);
        //Appelle de la méthode StartJourney
        //traveler.startJourney();

        //Création d'un conteneur Spring IOC
        //Lire la configuration des classes
        //Créer et gérer les Spring Beans
        //Une fois que le conteneur Spring IOC est créé,il recherche ce fichier de configuration pour configurer spring Beans
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(AppConfig.class);

        //Recupérer les spring bean depuis le conteneur spring IOC
        Car car = applicationContext.getBean(Car.class);
        car.move();

        Bike bike = applicationContext.getBean(Bike.class);
        bike.move();

        Traveler traveler = applicationContext.getBean(Traveler.class);
        traveler.startJourney();


    }
}
