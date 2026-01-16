package org.example;

import org.example.entities.Collection;
import org.example.entities.Videogames;
import org.example.entities.BoardGame;

import java.util.ArrayList;

public class Application {

    public static void main(String[] args) {

        Collection collezione = new Collection(new ArrayList<>());

        collezione.addGame(new Videogames(
                1L, "Zelda", 2023, 69.99,
                "Switch", 60));

        collezione.addGame(new BoardGame(
                2L, "Risiko", 1980, 39.99,
                6, 120));

        collezione.statistiche();
    }
}
