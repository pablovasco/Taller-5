package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Ingrediente;
import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoAjustadoTest
{
    private ProductoMenu corral;
    private ProductoAjustado corralAjustado;
    private Ingrediente lechuga;
    private Ingrediente tomate;
    private Ingrediente queso;

    @BeforeEach
    void setUp( ) throws Exception
    {
        corral = new ProductoMenu( "corral", 14000 );
        corralAjustado = new ProductoAjustado( corral );
        lechuga = new Ingrediente( "lechuga", 1000 );
        tomate = new Ingrediente( "tomate", 1000 );
        queso = new Ingrediente( "queso mozzarella", 2500 );
    }

    @AfterEach
    void tearDown( ) throws Exception
    {
    }

    // ---- getNombre ----

    @Test
    void testGetNombreDelegaAlProductoBase( )
    {
        assertEquals( "corral", corralAjustado.getNombre( ), "El nombre debe delegar al producto base" );
    }

    // ---- getPrecio ----

    @Test
    void testGetPrecioSinAjustes( )
    {
        assertEquals( 14000, corralAjustado.getPrecio( ), "Sin ajustes el precio debe ser igual al del producto base" );
    }

    @Test
    void testGetPrecioConUnAgregado( )
    {
        corralAjustado.agregarIngrediente( lechuga );
        assertEquals( 15000, corralAjustado.getPrecio( ), "Con lechuga (+1000) el precio debe ser 15000" );
    }

    @Test
    void testGetPrecioConMultiplesAgregados( )
    {
        corralAjustado.agregarIngrediente( lechuga );
        corralAjustado.agregarIngrediente( queso );
        assertEquals( 17500, corralAjustado.getPrecio( ), "Con lechuga+queso el precio debe ser 17500" );
    }

    @Test
    void testGetPrecioConIngredienteRepetido( )
    {
        corralAjustado.agregarIngrediente( lechuga );
        corralAjustado.agregarIngrediente( lechuga );
        assertEquals( 16000, corralAjustado.getPrecio( ), "Con lechuga x2 el precio debe ser 16000" );
    }

    @Test
    void testGetPrecioEliminadoNoReducePrecio( )
    {
        corralAjustado.eliminarIngrediente( tomate );
        assertEquals( 14000, corralAjustado.getPrecio( ), "Eliminar un ingrediente no debe reducir el precio" );
    }

    @Test
    void testGetPrecioConAgregadoYEliminado( )
    {
        corralAjustado.agregarIngrediente( queso );
        corralAjustado.eliminarIngrediente( tomate );
        assertEquals( 16500, corralAjustado.getPrecio( ), "Con queso agregado y tomate eliminado el precio debe ser 16500" );
    }

    // ---- generarTextoFactura ----

    @Test
    void testGenerarTextoFacturaSinAjustes( )
    {
        String expected = "corral\n            14000\n            14000\n";
        assertEquals( expected, corralAjustado.generarTextoFactura( ) );
    }

    @Test
    void testGenerarTextoFacturaConUnAgregado( )
    {
        corralAjustado.agregarIngrediente( lechuga );
        String expected = "corral\n            14000\n    +lechuga\n                1000\n            15000\n";
        assertEquals( expected, corralAjustado.generarTextoFactura( ) );
    }

    @Test
    void testGenerarTextoFacturaConUnEliminado( )
    {
        corralAjustado.eliminarIngrediente( tomate );
        String expected = "corral\n            14000\n    -tomate\n            14000\n";
        assertEquals( expected, corralAjustado.generarTextoFactura( ) );
    }

    @Test
    void testGenerarTextoFacturaConAgregadoYEliminado( )
    {
        corralAjustado.agregarIngrediente( lechuga );
        corralAjustado.eliminarIngrediente( tomate );
        String expected = "corral\n            14000\n    +lechuga\n                1000\n    -tomate\n            15000\n";
        assertEquals( expected, corralAjustado.generarTextoFactura( ) );
    }

    @Test
    void testGenerarTextoFacturaConMultiplesAgregados( )
    {
        corralAjustado.agregarIngrediente( lechuga );
        corralAjustado.agregarIngrediente( queso );
        String texto = corralAjustado.generarTextoFactura( );
        assertTrue( texto.contains( "    +lechuga" ) );
        assertTrue( texto.contains( "                1000" ) );
        assertTrue( texto.contains( "    +queso mozzarella" ) );
        assertTrue( texto.contains( "                2500" ) );
        assertTrue( texto.contains( "            17500" ) );
    }

    @Test
    void testGenerarTextoFacturaContieneNombreBase( )
    {
        assertTrue( corralAjustado.generarTextoFactura( ).contains( "corral" ) );
    }

    @Test
    void testGenerarTextoFacturaContienePrecioFinal( )
    {
        corralAjustado.agregarIngrediente( lechuga );
        assertTrue( corralAjustado.generarTextoFactura( ).contains( "15000" ) );
    }
}
