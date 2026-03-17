package Clase2.controllers;

import Clase2.models.Jugador;
import Clase2.models.Partida;
import Clase2.repositories.Jugadores;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
public class Controlador {

    // Punto 1: Mostrar los nombres de todos los jugadores separados por coma
    @GetMapping("peticion1")
    public String peticion1(Model model) {

        String nombres = Jugadores.lista.stream()
                .map(Jugador::getNombre)
                .collect(Collectors.joining(", "));

        model.addAttribute("nombres", nombres);

        return "vista1";
    }

    // Punto 2: Estadísticas de las puntuaciones de todas las partidas de todos los jugadores
    @GetMapping("peticion2")
    public String peticion2(Model model) {

        DoubleSummaryStatistics estadisticas = Jugadores.lista.stream()
                .flatMap(jugador -> jugador.getPartidas().stream())
                .collect(Collectors.summarizingDouble(Partida::getPuntuacion));

        model.addAttribute("conteo", estadisticas.getCount());
        model.addAttribute("sumatotal", estadisticas.getSum());
        model.addAttribute("promedio", estadisticas.getAverage());
        model.addAttribute("min", estadisticas.getMin());
        model.addAttribute("max", estadisticas.getMax());

        return "vista2";
    }

    // Punto 3: Lista de todas las partidas de todos los jugadores, luego lista de los nombres de los juegos
    @GetMapping("peticion3")
    public String peticion3(Model model) {

        List<Partida> todasLasPartidas = Jugadores.lista.stream()
                .flatMap(jugador -> jugador.getPartidas().stream())
                .toList();

        List<String> nombresJuegos = todasLasPartidas.stream()
                .map(Partida::getJuego)
                .toList();

        model.addAttribute("todasLasPartidas", todasLasPartidas);
        model.addAttribute("nombresJuegos", nombresJuegos);

        return "vista3";
    }

    // Punto 4: anyMatch y noneMatch sobre los jugadores
    @GetMapping("peticion4")
    public String peticion4(Model model) {

        Boolean sinPartidas = Jugadores.lista.stream()
                .anyMatch(jugador -> jugador.getPartidas().isEmpty());

        Boolean masDeUnaPartida = Jugadores.lista.stream()
                .anyMatch(jugador -> jugador.getPartidas().size() > 1);

        Boolean masDeTresPartidas = Jugadores.lista.stream()
                .noneMatch(jugador -> jugador.getPartidas().size() > 3);

        model.addAttribute("sinPartidas", sinPartidas);
        model.addAttribute("masDeUnaPartida", masDeUnaPartida);
        model.addAttribute("masDeTresPartidas", masDeTresPartidas);

        return "vista4";
    }

    // Punto 5: Obtener la partida que ha durado más tiempo de todas las partidas de todos los jugadores
    @GetMapping("peticion5")
    public String peticion5(Model model) {

        Optional<Partida> partidaMasLarga = Jugadores.lista.stream()
                .flatMap(jugador -> jugador.getPartidas().stream())
                .max((p1, p2) -> p1.getDuracionMinutos() - p2.getDuracionMinutos());

        model.addAttribute("partidaMasLarga", partidaMasLarga.orElse(null));

        return "vista5";
    }
}