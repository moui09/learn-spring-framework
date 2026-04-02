package Concepts;

import org.springframework.stereotype.Component;


/*Cette classe est importante, transforme-la en objet (bean) et
garde-la en mémoire pour que je puisse l’utiliser partout: @component*/

@Component
public class HelloService {

    //Méthode qui affiche une phrase
    public void sayHello(){
        System.out.println("Hello from Spring Bean using Annotations");
    }
}
