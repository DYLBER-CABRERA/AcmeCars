package org.example.models;


import java.util.List;

public class Twingo extends Auto{
    double total = calcularValorTotal();

    public Twingo(String codigo, String marca, String modelo, double precioBase, List<Accesorios> accesorios) {
        super(codigo, marca, modelo, precioBase, accesorios);
    }


   public double valorTotalDescuento(){
        return total *0.92;
   }

}

