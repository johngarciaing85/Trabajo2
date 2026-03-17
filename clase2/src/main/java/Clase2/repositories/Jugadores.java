package Clase2.repositories;

import Clase2.models.Jugador;
import Clase2.models.Partida;

import java.util.Arrays;
import java.util.List;

public class Jugadores {
//Todos los jgadores
    public final static List<Jugador> lista = Arrays.asList(
            new Jugador("Carlos", 22, "Colombia", "Experto",
                    List.of(new Partida("Minecraft", 120, 980),
                            new Partida("Fortnite", 45, 1500))),

            new Jugador("Valentina", 19, "México", "Intermedio",
                    List.of(new Partida("League of Legends", 60, 1200))),

            new Jugador("Andrés", 25, "Argentina", "Experto",
                    List.of(new Partida("Valorant", 50, 2000),
                            new Partida("CS:GO", 40, 1800),
                            new Partida("Apex Legends", 35, 1600))),

            new Jugador("Sofía", 17, "Chile", "Principiante",
                    List.of()),

            new Jugador("Miguel", 30, "España", "Experto",
                    List.of(new Partida("FIFA 24", 90, 2500),
                            new Partida("Warzone", 55, 1900))),

            new Jugador("Daniela", 21, "Colombia", "Intermedio",
                    List.of(new Partida("Overwatch", 70, 1350))),

            new Jugador("Sebastián", 27, "Perú", "Experto",
                    List.of(new Partida("Dota 2", 100, 3000),
                            new Partida("StarCraft II", 80, 2800))),

            new Jugador("Isabella", 23, "Venezuela", "Principiante",
                    List.of()),

            new Jugador("Felipe", 18, "Colombia", "Intermedio",
                    List.of(new Partida("Roblox", 30, 500),
                            new Partida("Among Us", 20, 300))),

            new Jugador("Camila", 24, "Brasil", "Experto",
                    List.of(new Partida("Valorant", 55, 2100),
                            new Partida("Fortnite", 40, 1700),
                            new Partida("Apex Legends", 45, 1850))),

            new Jugador("Tomás", 29, "Uruguay", "Intermedio",
                    List.of(new Partida("FIFA 24", 85, 2200))),

            new Jugador("Lucía", 20, "México", "Principiante",
                    List.of(new Partida("Minecraft", 60, 700))),

            new Jugador("Ricardo", 26, "Ecuador", "Experto",
                    List.of(new Partida("League of Legends", 65, 2600),
                            new Partida("Dota 2", 90, 2900))),

            new Jugador("Mariana", 25, "Colombia", "Intermedio",
                    List.of()),

            new Jugador("Alejandro", 31, "Argentina", "Experto",
                    List.of(new Partida("CS:GO", 50, 2300),
                            new Partida("Warzone", 60, 2100),
                            new Partida("Valorant", 45, 1950))),

            new Jugador("Natalia", 16, "Chile", "Principiante",
                    List.of(new Partida("Roblox", 25, 400))),

            new Jugador("Diego", 28, "España", "Experto",
                    List.of(new Partida("FIFA 24", 95, 2700),
                            new Partida("Overwatch", 75, 2400))),

            new Jugador("Valeria", 19, "Perú", "Intermedio",
                    List.of(new Partida("Among Us", 15, 250),
                            new Partida("Fortnite", 35, 1100))),

            new Jugador("Mateo", 23, "Bolivia", "Principiante",
                    List.of()),

            new Jugador("Sara", 45, "Colombia", "Intermedio",
                    List.of(new Partida("Minecraft", 110, 900),
                            new Partida("Stardew Valley", 150, 1050)))
    );
}