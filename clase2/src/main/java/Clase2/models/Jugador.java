package Clase2.models;

import java.util.List;

public class Jugador {

    private String nombre;
    private int edad;
    private String pais;
    private String nivel; // "Principiante", "Intermedio", "Experto"
    private List<Partida> partidas;

    public Jugador(String nombre, int edad, String pais, String nivel, List<Partida> partidas) {
        this.nombre = nombre;
        this.edad = edad;
        this.pais = pais;
        this.nivel = nivel;
        this.partidas = partidas;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getPais() { return pais; }
    public String getNivel() { return nivel; }
    public List<Partida> getPartidas() { return partidas; }
}