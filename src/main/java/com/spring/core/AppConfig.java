package com.spring.core;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean //Gérer l'instance de la classe
    //Creation d'une méthode Vehicle
    public Vehicle car(){
        return new Car(); //Renvoie une instance de voiture
    }

    @Bean
    public Vehicle bike (){
        return new Bike();
    }

    @Bean
    public Vehicle cycle(){
        return new Cycle();
    }

    @Bean
    public Traveler traveler(){
        return new Traveler(car());
    }
}
