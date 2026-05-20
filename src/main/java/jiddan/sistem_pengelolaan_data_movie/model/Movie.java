/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jiddan.sistem_pengelolaan_data_movie.model;

/**
 *
 * @author MJNJ
 */
public class Movie extends BaseEntity {
    private String judul;
    private double alur;
    private double penokohan;
    private double akting;
    private final double nilai;

    public Movie(String judul, double alur, double penokohan, double akting, double nilai, String id) {
        super(id);
        this.judul = judul;
        this.alur = alur;
        this.penokohan = penokohan;
        this.akting = akting;
        this.nilai = nilai;
    }

    public double getNilai() {
        return nilai;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public double getAlur() {
        return alur;
    }

    public void setAlur(double alur) {
        this.alur = alur;
    }

    public double getPenokohan() {
        return penokohan;
    }

    public void setPenokohan(double penokohan) {
        this.penokohan = penokohan;
    }

    public double getAkting() {
        return akting;
    }

    public void setAkting(double akting) {
        this.akting = akting;
    }
    
    public double hitungNilai() {
        return (this.alur + this.penokohan + this.akting) / 3;
    }
    
}
