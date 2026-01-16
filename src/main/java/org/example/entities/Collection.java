package org.example.entities;

import java.util.Comparator;
import java.util.List;

public class Collection {

    private List<Games> listaGiochi;

    public Collection(List<Games> listaGiochi) {
        this.listaGiochi = listaGiochi;
    }

    public List<Games> getListaGiochi() {
        return listaGiochi;
    }

    public void setListaGiochi(List<Games> listaGiochi) {
        this.listaGiochi = listaGiochi;
    }

    @Override
    public String toString() {
        return "GameCollection{" +
                "listaGiochi=" + listaGiochi +
                '}';
    }

    //  Aggiunge un gioco solo se non esiste già
    public void addGame(Games newGame) {
        boolean presente = listaGiochi.stream()
                .anyMatch(g -> g.getId().equals(newGame.getId()));

        if (presente) {
            throw new RuntimeException(
                    "Errore: il gioco con ID " + newGame.getId() + " è già presente"
            );
        }

        listaGiochi.add(newGame);
    }

    // Ricerca per ID
    public Games ricercaId(Long id) {
        return listaGiochi.stream()
                .filter(g -> g.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Il gioco con id " + id + " non è presente")
                );
    }

    //  Giochi con prezzo inferiore
    public List<Games> lowPrice(double price) {
        return listaGiochi.stream()
                .filter(g -> g.getPrice() < price)
                .toList();
    }

    //  BoardGame con numero di giocatori
    public List<BoardGame> numDiGiocatori (int n) {
        return listaGiochi.stream()
                .filter(g -> g instanceof BoardGame)
                .map(g -> (BoardGame) g)
                .filter(bg -> bg.getNumPlayers() == n)
                .toList();
    }

    // Rimuove per ID
    public void rimuoviPerId(Long id) {
        listaGiochi.removeIf(g -> g.getId().equals(id));
    }

    // Aggiorna elemento
    public void aggiorna(long id,String newTitle,double newPrice, int newYear ){
       Games gameFound=ricercaId(id);
       if (gameFound== null){
           throw new Exception("impossibile aggiornare"+ id);
           gameFound.setTitolo(newTitle);
           gameFound.setPrice(newPrice);
           gameFound.setAnnoPubblicazione(newYear);
           System.out.println("Aggiornamento eseguito");
       }
    }
    // Statistiche
    public void statistiche() {

        long videoGames = listaGiochi.stream()
                .filter(g -> g instanceof Videogames)
                .count();

        long boardGames = listaGiochi.stream()
                .filter(g -> g instanceof BoardGame)
                .count();

        listaGiochi.stream()
                .max(Comparator.comparingDouble(Games::getPrice))
                .ifPresent(g -> System.out.println("Gioco più caro: " + g));

        double averagePrice = listaGiochi.stream()
                .mapToDouble(Games::getPrice)
                .average()
                .orElse(0);

        System.out.println("Videogiochi: " + videoGames);
        System.out.println("Giochi da tavolo: " + boardGames);
        System.out.println("Prezzo medio: " + averagePrice);
    }

}