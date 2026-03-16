package com.miempresa.entidad;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProductoTest {
	private Producto producto;
	
	/**
	 * El método setUp() se ejecuta antes de cada prueba y se encarga de inicializar el objeto producto con un nombre "Camiseta" y un precio de 15.99. Esto asegura que cada prueba comience con un estado conocido del objeto producto, lo que permite realizar pruebas consistentes y confiables en los métodos de la clase Producto.
	 * @throws Exception
	 */

	@BeforeEach
	void setUp() throws Exception {
		producto = new Producto("Camiseta", 15.99);
		
		
	}
/**
 * 	El método testgetPrecio() verifica que el método getPrecio() de la clase Producto devuelve el precio correcto del producto. Se establece un precio esperado de 15.99 y se obtiene el precio real utilizando el método getPrecio() del objeto producto. Luego, se compara el resultado esperado con el resultado obtenido utilizando el método assertEquals() para asegurar que ambos valores sean iguales.
 */
	@Test
	void testgetPrecio() {
		double ResultadoEsperado= 15.99;
		double ResultadoObtenido= producto.getPrecio();
		assertEquals(ResultadoEsperado, ResultadoObtenido);

		
	}
	/**
	 * El método testgetNombre() verifica que el método getNombre() de la clase Producto devuelve el nombre correcto del producto. Se establece un nombre esperado de "Camiseta" y se obtiene el nombre real utilizando el método getNombre() del objeto producto. Luego, se compara el resultado esperado con el resultado obtenido utilizando el método assertEquals() para asegurar que ambos valores sean iguales.
	 */
	@Test
	void testgetNombre() {
		String ResultadoEsperado= "Camiseta";
		String ResultadoObtenido= producto.getNombre();
		assertEquals(ResultadoEsperado, ResultadoObtenido);
	}
	/**
	 * El método testsetNombre() verifica que el método setNombre() de la clase Producto establece correctamente el nombre del producto. Se establece un nuevo nombre "Pantalón" utilizando el método setNombre() del objeto producto, luego se obtiene el nombre real utilizando el método getNombre() y se compara con el nombre esperado "Pantalón" utilizando el método assertEquals() para asegurar que ambos valores sean iguales.
	 */
	@Test
	void testsetNombre() {
		producto.setNombre("Pantalón");
		String ResultadoEsperado= "Pantalón";
		String ResultadoObtenido= producto.getNombre();
		assertEquals(ResultadoEsperado, ResultadoObtenido);
	}
	/**
	 * El método testsetPrecio() verifica que el método setPrecio() de la clase Producto establece correctamente el precio del producto. Se establece un nuevo precio de 29.99 utilizando el método setPrecio() del objeto producto, luego se obtiene el precio real utilizando el método getPrecio() y se compara con el precio esperado 29.99 utilizando el método assertEquals() para asegurar que ambos valores sean iguales.
	 */
	@Test
	void testsetPrecio() {
		producto.setPrecio(29.99);
		double ResultadoEsperado= 29.99;
		double ResultadoObtenido= producto.getPrecio();
		assertEquals(ResultadoEsperado, ResultadoObtenido);
	}
	/**
	 * El método testsetPrecioNegativo() verifica que el método setPrecio() de la clase Producto lanza una excepción IllegalArgumentException cuando se intenta establecer un precio negativo. Se utiliza el método assertThrows() para capturar la excepción lanzada al intentar establecer un precio de -0.1, luego se obtiene el mensaje de la excepción y se verifica que contiene el mensaje esperado "El precio no puede ser negativo:" utilizando el método assertTrue().
	 */
	@Test
	void testsetPrecioNegativo() {
		IllegalArgumentException excepcion= assertThrows(IllegalArgumentException.class,()-> producto.setPrecio(-0.1));
		String mensajeEsperado= "El precio no puede ser negativo:";
		String mensajeObtenido= excepcion.getMessage();
		assertTrue(mensajeObtenido.contains(mensajeEsperado));
	}
}
	
