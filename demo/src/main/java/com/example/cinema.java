package com.example;

import java.util.ArrayList;

public class cinema {
    private ArrayList<Film>ListFilm ;

    public cinema() {
        this.ListFilm = new ArrayList<>();
    }

    public ArrayList<Film> getListFilm() {
        return this.ListFilm;
    }

    public void setListFilm(ArrayList<Film> listFilm) {
        this.ListFilm = listFilm;
    }

    public void ajouterFilm(Film film){

        getListFilm().add(film) ;
    }

    public void afficherFilms(){
        for (int i = 0; i < getListFilm().size(); i++) {

            System.out.println(getListFilm().get(i).afficherFilm());
            
        }
    }

    public int dureeTotaleFilms(){
        int somduree = 0; 
        for (int i = 0; i < getListFilm().size(); i++) {
            somduree += getListFilm().get(i).getDuree();
            
        }
        return somduree ;

    }

    public String filmPlusLong(){
        int dureeMax = getListFilm().get(0).getDuree() ;
        String filmPlusLong =  getListFilm().get(0).getTitre() ;

        for (int i = 0; i < getListFilm().size(); i++) {
            if (dureeMax < getListFilm().get(i).getDuree()) {
                dureeMax = getListFilm().get(i).getDuree();
                filmPlusLong = getListFilm().get(i).getTitre() ;
                
            }
            
        }
        return  filmPlusLong ;
    }
    





    
}
