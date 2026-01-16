package org.example;

import org.example.entities.Collection;
import org.example.entities.Videogames;

public class Application {

    public static void main(String[] args) {


                Collection collezione = new Collection;

                collezione.aggiungi(new Videogames(
                        "VG1", "Zelda", 2023, 69.99,
                        "Switch", 60, Genere.AVVENTURA));

                collezione.aggiungi(new GiocoDaTavolo(
                        "GT1", "Risiko", 1980, 39.99,
                        6, 120));

                collezione.statistiche();
            }
        }
}
