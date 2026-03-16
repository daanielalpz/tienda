package com.miempresa.entidad;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TiendaTest {
	private Tienda tienda;

	@BeforeEach
	void setUp() throws Exception {
		tienda=new Tienda();
		
	}
/**
 * El método testagregarProducto() verifica que al agregar un producto a la tienda, el número de productos en la tienda se incrementa correctamente. Se crea un producto, se agrega a la tienda y luego se compara el número esperado de productos con el número obtenido utilizando el método obtenerProductos() de la tienda.
 */
	@Test
	void testagregarProducto() {
		Producto producto1= new Producto("Camiseta", 15.99);
		tienda.agregarProducto(producto1);
		int resultadoEsperado= 1;
		int resultadoObtenido= tienda.obtenerProductos().size();
		assertEquals(resultadoEsperado, resultadoObtenido);
}
	/**
	 * El método testobtenerProductos() verifica que al agregar productos a la tienda, el número de productos obtenidos a través del método obtenerProductos() coincide con el número esperado. Se crean dos productos, se agregan a la tienda y luego se compara el número esperado de productos con el número obtenido utilizando el método obtenerProductos() de la tienda.
	 */
@Test
	void testobtenerProductos() {
		Producto producto1= new Producto("Camiseta", 15.99);
		Producto producto2= new Producto("Pantalón", 29.99);
		tienda.agregarProducto(producto1);
		tienda.agregarProducto(producto2);
		int resultadoEsperado= 2;
		int resultadoObtenido= tienda.obtenerProductos().size();
		assertEquals(resultadoEsperado, resultadoObtenido);
		
		
	}
/**
 * 	El método testcalcularPrecioTotal() verifica que al agregar productos a la tienda, el precio total calculado a través del método calcularPrecioTotal() coincide con el precio total esperado. Se crean dos productos, se agregan a la tienda y luego se compara el precio total esperado con el precio total obtenido utilizando el método calcularPrecioTotal() de la tienda. Se utiliza un margen de error de 0.01 para comparar los valores de tipo double.
 */
	@Test
	void testcalcularPrecioTotal() {
		Producto producto1= new Producto("Camiseta", 15.99);
		Producto producto2= new Producto("Pantalón", 29.99);
		tienda.agregarProducto(producto1);
		tienda.agregarProducto(producto2);
		double resultadoEsperado= 45.98;
		double resultadoObtenido= tienda.calcularPrecioTotal();
		assertEquals(resultadoEsperado, resultadoObtenido,0.01);
		
	}
}
