package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest
{
    private ProductoMenu corral;
    private ProductoMenu papas;
    private ProductoMenu precioZero;

    @BeforeEach
    void setUp( ) throws Exception
    {
        corral = new ProductoMenu( "corral", 14000 );
        papas = new ProductoMenu( "papas medianas", 5500 );
        precioZero = new ProductoMenu( "agua", 0 );
    }

    @AfterEach
    void tearDown( ) throws Exception
    {
    }

    @Test
    void testGetNombre( )
    {
        assertEquals( "corral", corral.getNombre( ), "El nombre del producto debe ser 'corral'" );
        assertEquals( "papas medianas", papas.getNombre( ), "El nombre del producto debe ser 'papas medianas'" );
    }

    @Test
    void testGetPrecio( )
    {
        assertEquals( 14000, corral.getPrecio( ), "El precio del corral debe ser 14000" );
        assertEquals( 5500, papas.getPrecio( ), "El precio de las papas medianas debe ser 5500" );
    }

    @Test
    void testGetPrecioZero( )
    {
        assertEquals( 0, precioZero.getPrecio( ), "El precio del producto con precio cero debe ser 0" );
    }

    @Test
    void testGenerarTextoFactura( )
    {
        String expected = "corral\n            14000\n";
        assertEquals( expected, corral.generarTextoFactura( ), "El texto de factura del corral no es el esperado" );
    }

    @Test
    void testGenerarTextoFacturaPapas( )
    {
        String expected = "papas medianas\n            5500\n";
        assertEquals( expected, papas.generarTextoFactura( ), "El texto de factura de las papas no es el esperado" );
    }

    @Test
    void testGenerarTextoFacturaPrecioZero( )
    {
        String expected = "agua\n            0\n";
        assertEquals( expected, precioZero.generarTextoFactura( ), "El texto de factura con precio 0 no es el esperado" );
    }

    @Test
    void testGenerarTextoFacturaContieneNombre( )
    {
        assertTrue( corral.generarTextoFactura( ).contains( "corral" ) );
    }

    @Test
    void testGenerarTextoFacturaContienePrecio( )
    {
        assertTrue( corral.generarTextoFactura( ).contains( "14000" ) );
    }
}
