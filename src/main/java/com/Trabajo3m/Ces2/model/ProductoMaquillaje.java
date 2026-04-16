package com.Trabajo3m.Ces2.model;

import java.util.Stack;
import java.util.function.Function; // Necesaria para el punto 5
import com.Trabajo3m.Ces2.enums.TipoProducto;
import com.Trabajo3m.Ces2.enums.MarcaMaquillaje;

public class ProductoMaquillaje {
    private String nombre;
    private TipoProducto tipo;
    private MarcaMaquillaje marca;
    private Stack<Integer> calificaciones;

    public ProductoMaquillaje() {
        this.calificaciones = new Stack<>();
    }

    public ProductoMaquillaje(String nombre, TipoProducto tipo, MarcaMaquillaje marca) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.marca = marca;
        this.calificaciones = new Stack<>();
    }

    public void agregarCalificacion(int c) {
        calificaciones.push(c);
    }

    /**
     * PUNTO 5: Método que recibe una función para calcular el total.
     * Recibe la interfaz Function<T,R> del punto 4.
     */
    public int verTotalCalificaciones(Function<ProductoMaquillaje, Integer> funcionSuma) {
        // Ejecuta la función pasando 'this' (el producto actual) como parámetro 
        return funcionSuma.apply(this);
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public TipoProducto getTipo() { return tipo; }
    public void setTipo(TipoProducto tipo) { this.tipo = tipo; }
    public MarcaMaquillaje getMarca() { return marca; }
    public void setMarca(MarcaMaquillaje marca) { this.marca = marca; }
    public Stack<Integer> getCalificaciones() { return calificaciones; }
}