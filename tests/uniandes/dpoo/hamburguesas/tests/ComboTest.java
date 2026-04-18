package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ComboTest
{
    private ProductoMenu corral;
    private ProductoMenu papas;
    private ProductoMenu gaseosa;
    private ArrayList<ProductoMenu> itemsComboCorral;
    private Combo comboCorral;

    @BeforeEach
    void setUp( ) throws Exception
    {
        corral = new ProductoMenu( "corral", 14000 );
        papas = new ProductoMenu( "papas medianas", 5500 );
        gaseosa = new ProductoMenu( "gaseosa", 5000 );
        itemsComboCorral = new ArrayList<>( );
        itemsComboCorral.add( corral );
        itemsComboCorral.add( papas );
        itemsComboCorral.add( gaseosa );
        // 14000 + 5500 + 5000 = 24500, descuento 10% => 24500 * 0.90 = 22050
        comboCorral = new Combo( "combo corral", 0.10, itemsComboCorral );
    }

    @AfterEach
    void tearDown( ) throws Exception
    {
    }

    // ---- getNombre ----

    @Test
    void testGetNombre( )
    {
        assertEquals( "combo corral", comboCorral.getNombre( ), "El nombre del combo debe ser 'combo corral'" );
    }

    // ---- getPrecio ----

    @Test
    void testGetPrecioConDescuento10Porciento( )
    {
        // suma = 24500, aplicando 10% descuento: 24500 * (1 - 0.10) = 22050
        assertEquals( 22050, comboCorral.getPrecio( ), "El precio con 10% de descuento debe ser 22050" );
    }

    @Test
    void testGetPrecioSinDescuento( )
    {
        ArrayList<ProductoMenu> items = new ArrayList<>( );
        items.add( corral );
        items.add( papas );
        Combo sinDescuento = new Combo( "sin descuento", 0.0, items );
        // 14000 + 5500 = 19500, sin descuento
        assertEquals( 19500, sinDescuento.getPrecio( ), "Sin descuento el precio debe ser la suma de los productos" );
    }

    @Test
    void testGetPrecioDescuentoTotal( )
    {
        ArrayList<ProductoMenu> items = new ArrayList<>( );
        items.add( corral );
        Combo gratis = new Combo( "combo gratis", 1.0, items );
        assertEquals( 0, gratis.getPrecio( ), "Con 100% de descuento el precio debe ser 0" );
    }

    @Test
    void testGetPrecioConDescuento7Porciento( )
    {
        ArrayList<ProductoMenu> items = new ArrayList<>( );
        items.add( new ProductoMenu( "todoterreno", 25000 ) );
        items.add( new ProductoMenu( "papas grandes", 6900 ) );
        items.add( gaseosa );
        Combo comboTodo = new Combo( "combo todoterreno", 0.07, items );
        // 25000 + 6900 + 5000 = 36900, con 7% descuento: 36900 * 0.93 = 34317
        assertEquals( 34317, comboTodo.getPrecio( ), "El precio con 7% de descuento debe ser 34317" );
    }

    @Test
    void testGetPrecioConUnSoloItem( )
    {
        ArrayList<ProductoMenu> items = new ArrayList<>( );
        items.add( corral );
        Combo comboSimple = new Combo( "simple", 0.10, items );
        // 14000 * 0.90 = 12600
        assertEquals( 12600, comboSimple.getPrecio( ) );
    }

    @Test
    void testGetPrecioConDescuento95Porciento( )
    {
        ArrayList<ProductoMenu> items = new ArrayList<>( );
        items.add( new ProductoMenu( "especial", 24000 ) );
        items.add( papas );
        items.add( gaseosa );
        Combo comboEspecial = new Combo( "combo especial", 0.095, items );
        // 24000 + 5500 + 5000 = 34500, con 9.5%: 34500 * 0.905 = 31222.5 => (int) 31222
        assertEquals( 31222, comboEspecial.getPrecio( ) );
    }

    // ---- generarTextoFactura ----

    @Test
    void testGenerarTextoFacturaContieneNombreCombo( )
    {
        String texto = comboCorral.generarTextoFactura( );
        assertTrue( texto.contains( "Combo combo corral" ), "El texto de factura debe contener el nombre del combo" );
    }

    @Test
    void testGenerarTextoFacturaContieneDescuento( )
    {
        String texto = comboCorral.generarTextoFactura( );
        assertTrue( texto.contains( "Descuento:" ), "El texto de factura debe contener la palabra 'Descuento:'" );
    }

    @Test
    void testGenerarTextoFacturaContieneValorDescuento( )
    {
        String texto = comboCorral.generarTextoFactura( );
        assertTrue( texto.contains( "0.1" ), "El texto de factura debe mostrar el valor del descuento" );
    }

    @Test
    void testGenerarTextoFacturaContienePrecio( )
    {
        String texto = comboCorral.generarTextoFactura( );
        assertTrue( texto.contains( "22050" ), "El texto de factura debe contener el precio calculado" );
    }

    @Test
    void testGenerarTextoFacturaFormatoCompleto( )
    {
        String texto = comboCorral.generarTextoFactura( );
        String expected = "Combo combo corral\n Descuento: 0.1\n            22050\n";
        assertEquals( expected, texto );
    }
}
