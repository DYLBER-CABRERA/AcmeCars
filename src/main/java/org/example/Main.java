package org.example;
import org.example.models.Aveo;
import org.example.models.Twingo;
import org.example.models.Accesorios;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        Twingo twingo = new Twingo("001", "Renault", "Twingo", 15000, List.of(new Accesorios("A1", "Aire Acondicionado"), new Accesorios("A2", "Radio")));
        Aveo aveo = new Aveo("002", "Chevrolet", "Aveo", 18000, List.of(new Accesorios("A3", "Sunroof"), new Accesorios("A4", "GPS"), new Accesorios("A5", "Leather Seats")));
        System.out.println("Valor total del Twingo: " + twingo.calcularValorTotal());
        System.out.println("Valor total del Twingo: " + twingo.valorTotalDescuento());

        System.out.println("Valor total del Aveo: " + aveo.calcularValorTotal());
    }
}