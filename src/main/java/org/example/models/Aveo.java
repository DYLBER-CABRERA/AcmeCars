package org.example.models;


import java.util.List;

public class Aveo extends Auto {

    public Aveo(String codigo, String marca, String modelo, double precioBase, List<Accesorios> accesorios) {
        super(codigo, marca, modelo, precioBase, accesorios);
}

@Override
    public double calcularValorTotal() {
        return super.calcularValorTotal();
}
}
