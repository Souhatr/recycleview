package com.example.recyclerviewmovie;

public class Movie {
    private String nom;
    private String year;
    private String genre;

    public Movie(String nom,String year,String genre) {
        this.nom=nom;
        this.genre=genre;
        this.year=year;
    }

    public String getNom() {
        return nom;
    }

    public String getYear() {
        return year;
    }

    public String getGenre() {
        return genre;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
}
