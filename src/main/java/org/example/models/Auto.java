package org.example.models;

import org.example.interfaces.ValorTotal;
import org.example.models.Accesorios;

import java.util.List;

public abstract class Auto implements ValorTotal  {
    private String codigo;
    private String marca;
    private String modelo;
    private double precioBase;
    private List<Accesorios> accesorios;


    public Auto(String codigo, String marca, String modelo, double precioBase, List<Accesorios> accesorios) {

        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.precioBase = precioBase;
        this.accesorios = accesorios;
    }

    // Getters
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public double getPrecioBase() {
        return precioBase;
    }
    public String getCodigo() {
        return codigo;
    }
    public List<Accesorios> getAccesorios() {
        return accesorios;
    }

    // Setters
    public String setCodigo(String codigo) {
        return this.codigo = codigo;
    }

    public String setMarca(String marca) {
        return this.marca = marca;
    }
    public String setModelo(String modelo) {
        return this.modelo = modelo;
    }
    public double setPrecioBase(double precioBase) {
        return this.precioBase = precioBase;
    }
    public List<Accesorios> setAccesorios(List<Accesorios> accesorios) {
        return this.accesorios = accesorios;
    }

    @Override
    public double calcularValorTotal() {
        double total = getPrecioBase();

        int cantidadAccesorios = getAccesorios().size();
        total += total* (0.05 * cantidadAccesorios);

        return total;
    }

    @Override
    public String toString() {
        return "Auto{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", precioBase=" + precioBase +
                '}';
    }



}
