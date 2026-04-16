package com.Trabajo3m.Ces2.controller;

import com.Trabajo3m.Ces2.model.Maquillador;
import com.Trabajo3m.Ces2.model.ProductoMaquillaje;
import com.Trabajo3m.Ces2.enums.TipoProducto;
import com.Trabajo3m.Ces2.enums.MarcaMaquillaje;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.function.Function;
import java.util.*;
import java.util.stream.Collectors;
@Controller
public class MaquillajeController {

    @GetMapping("/Vista1")
    public String mostrarVista1(Model model) {

        List<ProductoMaquillaje> lista = new ArrayList<>();
        
        ProductoMaquillaje p1 = new ProductoMaquillaje("Base Fit Me", TipoProducto.BASE, MarcaMaquillaje.MAYBELLINE);
        p1.agregarCalificacion(5);
        p1.agregarCalificacion(4);

        lista.add(p1);
        lista.add(new ProductoMaquillaje("Labial Matte", TipoProducto.LABIAL, MarcaMaquillaje.LOREAL));

        model.addAttribute("productos", lista);
        model.addAttribute("titulo", "Listado de Productos de Maquillaje");

        return "Vista1";
        
    }

    @GetMapping("/Vista2")
public String mostrarVista2(Model model) {
    
    Stack<ProductoMaquillaje> stackProductos = new Stack<>();
    
    
    for (int i = 1; i <= 5; i++) {
        ProductoMaquillaje p = new ProductoMaquillaje("Producto " + i, TipoProducto.BASE, MarcaMaquillaje.MAYBELLINE);
        
        for (int j = 0; j < 5; j++) { p.agregarCalificacion(5); }
        stackProductos.push(p);
    }

    
    Maquillador maquillador = new Maquillador("Entrenador Principal", TipoProducto.BASE, MarcaMaquillaje.MAYBELLINE);
    Deque<ProductoMaquillaje> dequeProductos = new ArrayDeque<>(stackProductos);
    maquillador.setProductos(dequeProductos);

    
    List<String> datosStack = new ArrayList<>();
    List<String> datosDeque = new ArrayList<>();

    
    ListIterator<ProductoMaquillaje> listIter = stackProductos.listIterator();
    while (listIter.hasNext()) {
        ProductoMaquillaje p = listIter.next();
        datosStack.add("Nombre: " + p.getNombre() + ", Tipo: " + p.getTipo() + ", Marca: " + p.getMarca());
    }

    
    Iterator<ProductoMaquillaje> dequeIter = maquillador.getProductos().iterator();
    while (dequeIter.hasNext()) {
        ProductoMaquillaje p = dequeIter.next();
        datosDeque.add("Maquillador tiene: " + p.getNombre() + " (" + p.getMarca() + ")");
    }


    model.addAttribute("listaStack", datosStack);
    model.addAttribute("listaDeque", datosDeque);
    model.addAttribute("titulo", "Punto 2 - Procesamiento con Iteradores");

    return "Vista2";
    }
@GetMapping("/Vista3")
public String mostrarVista3(Model model) {

    Stack<ProductoMaquillaje> productosStack = new Stack<>();
    productosStack.push(new ProductoMaquillaje("Base Fit Me", TipoProducto.BASE, MarcaMaquillaje.MAYBELLINE));
    productosStack.push(new ProductoMaquillaje("Labial MAC", TipoProducto.LABIAL, MarcaMaquillaje.MAC));
    
    Deque<ProductoMaquillaje> dequeJugadores = new ArrayDeque<>(productosStack);

    List<String> nombresFiltrados = dequeJugadores.stream()
            .filter(p -> p.getMarca() == MarcaMaquillaje.MAC)
            .map(ProductoMaquillaje::getNombre)
            .collect(Collectors.toList());

    model.addAttribute("nombres", nombresFiltrados);
    model.addAttribute("titulo", "Punto 3 - Programación Funcional");


    return "Vista3"; 
}
@GetMapping("/Vista4")
public String mostrarVista4(Model model) {

    ProductoMaquillaje p = new ProductoMaquillaje("Sombras Pro", TipoProducto.SOMBRA, MarcaMaquillaje.MAC);
    p.agregarCalificacion(5);
    p.agregarCalificacion(4);
    p.agregarCalificacion(5);
    p.agregarCalificacion(3);
    p.agregarCalificacion(5);

    Function<ProductoMaquillaje, Integer> sumarGoles = (jugador) -> {
        return jugador.getCalificaciones().stream()
                      .mapToInt(Integer::intValue)
                      .sum();
    };

    
    int total = sumarGoles.apply(p);

    model.addAttribute("producto", p);
    model.addAttribute("totalSuma", total);
    model.addAttribute("titulo", "Punto 4 - Interface Function<T,R>");

    return "Vista4";
}
    @GetMapping("/Vista5")
public String mostrarVista5(Model model) {
   
    ProductoMaquillaje p = new ProductoMaquillaje("Corrector de Ojeras", TipoProducto.BASE, MarcaMaquillaje.LOREAL);
    p.agregarCalificacion(4);
    p.agregarCalificacion(5);
    p.agregarCalificacion(4);

    Function<ProductoMaquillaje, Integer> funcionCalculo = (prod) -> {
        return prod.getCalificaciones().stream()
                   .mapToInt(Integer::intValue)
                   .sum();
    };

    int totalFinal = p.verTotalCalificaciones(funcionCalculo);

    model.addAttribute("producto", p);
    model.addAttribute("resultado", totalFinal);
    model.addAttribute("titulo", "Punto 5 - Método con Parámetro Funcional");

    return "Vista5";
}
}