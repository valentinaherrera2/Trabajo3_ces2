package com.Trabajo3m.Ces2.model; 

import java.util.Deque;

import com.Trabajo3m.Ces2.enums.TipoProducto;
import com.Trabajo3m.Ces2.enums.MarcaMaquillaje;

public class Maquillador {

    private String nombre;
    private TipoProducto tipo;
    private MarcaMaquillaje marca;
    private Deque<ProductoMaquillaje> productos;

    public Maquillador() {}

    public Maquillador(String nombre, TipoProducto tipo, MarcaMaquillaje marca) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.marca = marca;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTipo(TipoProducto tipo) {
        this.tipo = tipo;
    }

    public void setMarca(MarcaMaquillaje marca) {
        this.marca = marca;
    }

    public void setProductos(Deque<ProductoMaquillaje> productos) {
        this.productos = productos;
    }

    public Deque<ProductoMaquillaje> getProductos() {
        return productos;
    }

    // Te agregué estos getters que te faltaban para que sea funcional
    public String getNombre() { return nombre; }
    public TipoProducto getTipo() { return tipo; }
    public MarcaMaquillaje getMarca() { return marca; }
}