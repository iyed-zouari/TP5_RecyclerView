package com.iset.rcyclerviewmovie;

public class Movie {
    String title;
    String genre;
    String year;
    private int imgRes;
    public Movie(String title, String genre, String year) {
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.imgRes = 0;
    }
    public Movie(String title, int imgRes) {
        this.title = title;
        this.imgRes = imgRes;
    }

    public String getGenre() {
        return genre;
    }

    public String getTitle() {
        return title;
    }
    public String getYear() {
        return year;
    }
    public int getImgRes() { return imgRes; }
}
