package Concepts;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

//Voici la classe principale où je définis comment mon application doit fonctionner.
@Configuration
//Parcours le dossier Concepts et récupère toutes les classes annotées avec @Component.
@ComponentScan(basePackages = "Concepts")
public class AppConfig {
}
