package com.example;

public class Main {
    public static void main(String[] args) {


        System.out.println("Hello world!");
        System.out.println("Presentation des livres de notre cinéma");

        Film f1 = new Film("Expatrier", "Alex", 100) ;
        Film f2 = new Film("godfather", "Alcapone", 300) ;
        Film f3 = new Film("Le bon et le méchant", "Bruno", 180) ;

        cinema c1 = new cinema();

        c1.ajouterFilm(f1);
        c1.ajouterFilm(f2);
        c1.ajouterFilm(f3);

        c1.afficherFilms();
        System.out.println("le film le plus long est : " + c1.filmPlusLong()+ " et la durée totale de nos films est, " +c1.dureeTotaleFilms()+ " min");




    }
}