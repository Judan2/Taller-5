package uniandes.dpoo.hamburguesas.tests;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.Ingrediente;


public class ProductoAjustadoTest {

    private ProductoMenu productoBase;
    private ProductoAjustado productoAjustado;
    private Ingrediente queso;
    private Ingrediente tomate;

    @Before
    public void setUp() {
        // Crear producto base
        productoBase = new ProductoMenu("Hamburguesa", 15000);
        
        // Crear producto ajustado
        productoAjustado = new ProductoAjustado(productoBase);
        
        // Crear ingredientes para las pruebas
        queso = new Ingrediente("Queso", 2000);
        tomate = new Ingrediente("Tomate", 1000);
    }

    @Test
    public void testConstructor() {
        // Verifica que el constructor cree correctamente el objeto
        assertNotNull(productoAjustado);
    }

    @Test
    public void testGetNombre() {
        // El nombre del ajustado debe ser igual al del producto base
        String resultado = productoAjustado.getNombre();
        assertEquals("Hamburguesa", resultado);
    }

    @Test
    public void testGetPrecioSinModificaciones() {
        // Sin agregar/eliminar ingredientes, el precio debe ser igual al base
        int resultado = productoAjustado.getPrecio();
        assertEquals(15000, resultado);
    }

    @Test
    public void testGetPrecioConIngredienteAgregado() {
        // Al agregar un ingrediente, el precio debe aumentar
        productoAjustado.agregarIngrediente(queso);
        int resultado = productoAjustado.getPrecio();
        assertEquals(17000, resultado); // 15000 + 2000
    }

    @Test
    public void testGetPrecioConVariosIngredientesAgregados() {
        // Al agregar múltiples ingredientes, el precio debe sumar todos
        productoAjustado.agregarIngrediente(queso);
        productoAjustado.agregarIngrediente(tomate);
        int resultado = productoAjustado.getPrecio();
        assertEquals(18000, resultado); // 15000 + 2000 + 1000
    }

    @Test
    public void testGenerarTextoFactura() {
        // Prueba que generarTextoFactura() genera el texto correcto
        String resultado = productoAjustado.generarTextoFactura();
        
        // Debe contener el nombre del producto
        assertTrue(resultado.contains("Hamburguesa"));
        
        // Debe contener el precio
        assertTrue(resultado.contains("15000"));
    }

    @Test
    public void testGenerarTextoFacturaConIngredienteAgregado() {
        // Al agregar ingrediente, debe aparecer en el texto
        productoAjustado.agregarIngrediente(queso);
        String resultado = productoAjustado.generarTextoFactura();
        
        // Debe contener el símbolo de "agregado"
        assertTrue(resultado.contains("+"));
        
        // Debe contener el nombre del ingrediente
        assertTrue(resultado.contains("Queso"));
    }

    @Test
    public void testGenerarTextoFacturaConIngredienteEliminado() {
        // Al eliminar ingrediente, debe aparecer en el texto
        productoAjustado.eliminarIngrediente(tomate);
        String resultado = productoAjustado.generarTextoFactura();
        
        // Debe contener el símbolo de "eliminado"
        assertTrue(resultado.contains("-"));
        
        // Debe contener el nombre del ingrediente
        assertTrue(resultado.contains("Tomate"));
    }

    @Test
    public void testProductoAjustadoMultiple() {
        // Prueba con múltiples ajustes
        productoAjustado.agregarIngrediente(queso);
        productoAjustado.agregarIngrediente(tomate);
        productoAjustado.eliminarIngrediente(tomate);
        
        String resultado = productoAjustado.generarTextoFactura();
        
        // Debe contener ambos símbolos
        assertTrue(resultado.contains("+"));
        assertTrue(resultado.contains("-"));
    }

}

