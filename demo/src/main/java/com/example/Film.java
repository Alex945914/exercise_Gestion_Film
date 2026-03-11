package com.example;

public class Film {
    private String titre ; 
    private String realisateur ;
    private int duree ;

    public Film(String titre, String realisateur, int duree) {
        this.titre = titre;
        this.realisateur = realisateur;
        this.duree = duree;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getRealisateur() {
        return realisateur;
    }

    public void setRealisateur(String realisateur) {
        this.realisateur = realisateur;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    public String afficherFilm(){
        return "Ce film a pour titre : "+ getTitre()+ " , realiser par "+ getRealisateur()+ " et a une durée de  "+getDuree()+ " min , categorie : " +Categorie();
    }

    public String Categorie(){
        if (this.duree < 120 ) {

        return " Court" ;
    
        }else if( this.duree <= 180){

            return " Moyen";
        }
        return " Long";


    }
    

    
}
