package com.miempresa.entidad;

import java.util.ArrayList;
import java.util.List;

/**
 * La clase Tienda representa una tienda que contiene una lista de productos.
 * Proporciona métodos para agregar productos, obtener la lista de productos
 * y calcular el precio total de todos los productos en la tienda.
 */
public class Tienda {
    private List<Producto> productos;

 /**
  *  Constructor de la clase Tienda. Inicializa la lista de productos. 
  *  */
    public Tienda() {
        this.productos = new ArrayList<>();
    }
/**
 * Agrega un producto a la tienda.
 */

    public void agregarProducto(Producto p) {
        productos.add(p);
    }
/**
 * Devuelve una lista de productos en la tienda. Se devuelve una nueva lista para evitar modificaciones externas a la lista interna de la tienda.
 * @return
 */

    public List<Producto> obtenerProductos() {
        return new ArrayList<>(productos);
    }
/**
 * Calcula el precio total de todos los productos en la tienda sumando los precios individuales de cada producto.
 * @return
 */

    public double calcularPrecioTotal() {
        return productos.stream().mapToDouble(Producto::getPrecio).sum();
    }
}