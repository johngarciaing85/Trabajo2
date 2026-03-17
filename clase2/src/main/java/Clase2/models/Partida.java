package Clase2.models;

public class Partida {

    private String juego;
    private int duracionMinutos;
    private int puntuacion;

    public Partida(String juego, int duracionMinutos, int puntuacion) {
        this.juego = juego;
        this.duracionMinutos = duracionMinutos;
        this.puntuacion = puntuacion;
    }

    public String getJuego() { return juego; }
    public int getDuracionMinutos() { return duracionMinutos; }
    public int getPuntuacion() { return puntuacion; }
}