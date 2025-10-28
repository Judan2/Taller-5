package uniandes.dpoo.hamburguesas.tests;


import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest {

	private ProductoMenu producto; 
	
	public void setUp() {
		producto = new ProductoMenu("Hamburguesa", 15000);
	}
    public void testGetNombre() {
        // Arrange se hace en setup
        // Act
        String resultado = producto.getNombre();
        // Assert
        assertEquals("Hamburguesa", resultado);
    }
	
}
