package org.example.models;

public class Accesorios {
    private String codigo;
    private String nombre;
    public Accesorios(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }
    public String getCodigo() {
        return codigo;
    }
    public String getNombre() {
        return nombre;
    }
    public String setCodigo(String codigo) {
        return this.codigo = codigo;
    }
    public String setNombre(String nombre) {
        return this.nombre = nombre;
    }
}
