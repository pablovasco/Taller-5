package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.Ingrediente;
import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class PedidoTest
{
    private Pedido pedido;
    private ProductoMenu corral;
    private ProductoMenu papas;
    private ProductoMenu gaseosa;

    @BeforeEach
    void setUp( ) throws Exception
    {
        // Reinicia el contador estático para que los ids sean predecibles
        Field field = Pedido.class.getDeclaredField( "numeroPedidos" );
        field.setAccessible( true );
        field.setInt( null, 0 );

        pedido = new Pedido( "Juan Perez", "Calle 1 # 2-3" );
        corral = new ProductoMenu( "corral", 14000 );
        papas = new ProductoMenu( "papas medianas", 5500 );
        gaseosa = new ProductoMenu( "gaseosa", 5000 );
    }

    @AfterEach
    void tearDown( ) throws Exception
    {
    }

    // ---- getIdPedido ----

    @Test
    void testGetIdPedidoPrimerPedido( )
    {
        assertEquals( 0, pedido.getIdPedido( ), "El primer pedido debe tener id 0" );
    }

    @Test
    void testNumeroPedidosIncrementa( )
    {
        Pedido segundo = new Pedido( "Maria Lopez", "Calle 2" );
        assertEquals( 1, segundo.getIdPedido( ), "El segundo pedido debe tener id 1" );
    }

    // ---- getNombreCliente ----

    @Test
    void testGetNombreCliente( )
    {
        assertEquals( "Juan Perez", pedido.getNombreCliente( ), "El nombre del cliente no es el esperado" );
    }

    // ---- getPrecioTotalPedido ----

    @Test
    void testGetPrecioTotalPedidoVacio( )
    {
        assertEquals( 0, pedido.getPrecioTotalPedido( ), "El pedido vacío debe tener precio total 0" );
    }

    @Test
    void testGetPrecioTotalConUnProductoMenu( )
    {
        pedido.agregarProducto( corral );
        // Neto=14000, IVA=(int)(14000*0.19)=2660, Total=16660
        assertEquals( 16660, pedido.getPrecioTotalPedido( ) );
    }

    @Test
    void testGetPrecioTotalConMultiplesProductos( )
    {
        pedido.agregarProducto( corral );
        pedido.agregarProducto( papas );
        pedido.agregarProducto( gaseosa );
        // Neto=24500, IVA=(int)(24500*0.19)=4655, Total=29155
        assertEquals( 29155, pedido.getPrecioTotalPedido( ) );
    }

    @Test
    void testGetPrecioTotalConProductoAjustado( )
    {
        ProductoAjustado ajustado = new ProductoAjustado( corral );
        ajustado.agregarIngrediente( new Ingrediente( "lechuga", 1000 ) );
        pedido.agregarProducto( ajustado );
        // Neto=15000, IVA=(int)(15000*0.19)=2850, Total=17850
        assertEquals( 17850, pedido.getPrecioTotalPedido( ) );
    }

    @Test
    void testGetPrecioTotalConCombo( )
    {
        ArrayList<ProductoMenu> items = new ArrayList<>( );
        items.add( corral );
        items.add( papas );
        items.add( gaseosa );
        Combo combo = new Combo( "combo corral", 0.10, items );
        pedido.agregarProducto( combo );
        // Precio combo = (int)(24500 * 0.90) = 22050
        // IVA = (int)(22050 * 0.19) = 4189
        // Total = 22050 + 4189 = 26239
        assertEquals( 26239, pedido.getPrecioTotalPedido( ) );
    }

    @Test
    void testIVAEs19Porciento( )
    {
        pedido.agregarProducto( corral );
        // Neto = 14000, IVA debe ser (int)(14000 * 0.19) = 2660
        // Total = neto + IVA = 14000 + 2660 = 16660
        int total = pedido.getPrecioTotalPedido( );
        // total = neto + iva => iva = total - neto
        // Si neto=14000 y total=16660 entonces iva=2660
        assertEquals( 16660, total );
    }

    // ---- agregarProducto ----

    @Test
    void testAgregarMultiplesProductos( )
    {
        pedido.agregarProducto( corral );
        pedido.agregarProducto( papas );
        // Neto = 19500, IVA = (int)(19500*0.19) = 3705, Total = 23205
        assertEquals( 23205, pedido.getPrecioTotalPedido( ) );
    }

    // ---- generarTextoFactura ----

    @Test
    void testGenerarTextoFacturaContieneNombreCliente( )
    {
        String factura = pedido.generarTextoFactura( );
        assertTrue( factura.contains( "Cliente: Juan Perez" ), "La factura debe contener el nombre del cliente" );
    }

    @Test
    void testGenerarTextoFacturaContieneDireccion( )
    {
        String factura = pedido.generarTextoFactura( );
        assertTrue( factura.contains( "Dirección: Calle 1 # 2-3" ), "La factura debe contener la dirección del cliente" );
    }

    @Test
    void testGenerarTextoFacturaContieneSeparadores( )
    {
        String factura = pedido.generarTextoFactura( );
        assertTrue( factura.contains( "----------------" ) );
    }

    @Test
    void testGenerarTextoFacturaContienePrecioNeto( )
    {
        pedido.agregarProducto( corral );
        pedido.agregarProducto( papas );
        String factura = pedido.generarTextoFactura( );
        assertTrue( factura.contains( "Precio Neto:  19500" ) );
    }

    @Test
    void testGenerarTextoFacturaContieneIVA( )
    {
        pedido.agregarProducto( corral );
        pedido.agregarProducto( papas );
        String factura = pedido.generarTextoFactura( );
        assertTrue( factura.contains( "IVA:          3705" ) );
    }

    @Test
    void testGenerarTextoFacturaContienePrecioTotal( )
    {
        pedido.agregarProducto( corral );
        pedido.agregarProducto( papas );
        String factura = pedido.generarTextoFactura( );
        assertTrue( factura.contains( "Precio Total: 23205" ) );
    }

    @Test
    void testGenerarTextoFacturaFormatoCompleto( )
    {
        pedido.agregarProducto( corral );
        String expected = "Cliente: Juan Perez\n"
                + "Dirección: Calle 1 # 2-3\n"
                + "----------------\n"
                + "corral\n"
                + "            14000\n"
                + "----------------\n"
                + "Precio Neto:  14000\n"
                + "IVA:          2660\n"
                + "Precio Total: 16660\n";
        assertEquals( expected, pedido.generarTextoFactura( ) );
    }

    @Test
    void testGenerarTextoFacturaPedidoVacioFormatoCompleto( )
    {
        String factura = pedido.generarTextoFactura( );
        assertTrue( factura.contains( "Precio Neto:  0" ) );
        assertTrue( factura.contains( "IVA:          0" ) );
        assertTrue( factura.contains( "Precio Total: 0" ) );
    }

    // ---- guardarFactura ----

    @Test
    void testGuardarFacturaCrealArchivo( ) throws Exception
    {
        pedido.agregarProducto( corral );
        File tempFile = File.createTempFile( "factura_test_", ".txt" );
        tempFile.deleteOnExit( );
        pedido.guardarFactura( tempFile );
        assertTrue( tempFile.exists( ), "El archivo de factura debe existir tras guardarFactura" );
    }

    @Test
    void testGuardarFacturaContenidoCorrecto( ) throws Exception
    {
        pedido.agregarProducto( corral );
        File tempFile = File.createTempFile( "factura_test_", ".txt" );
        tempFile.deleteOnExit( );
        pedido.guardarFactura( tempFile );

        String contenido = new String( Files.readAllBytes( tempFile.toPath( ) ) );
        assertTrue( contenido.contains( "Cliente: Juan Perez" ) );
        assertTrue( contenido.contains( "corral" ) );
        assertTrue( contenido.contains( "14000" ) );
        assertTrue( contenido.contains( "Precio Total: 16660" ) );
    }

    @Test
    void testGuardarFacturaArchivoInexistenteLanzaExcepcion( )
    {
        assertThrows( Exception.class, ( ) ->
        {
            pedido.guardarFactura( new File( "./directorio_inexistente_xyz_abc/factura.txt" ) );
        } );
    }

    @Test
    void testGuardarFacturaContenidoIgualAGenerarTexto( ) throws Exception
    {
        pedido.agregarProducto( corral );
        pedido.agregarProducto( papas );
        File tempFile = File.createTempFile( "factura_test_", ".txt" );
        tempFile.deleteOnExit( );
        pedido.guardarFactura( tempFile );

        String contenidoArchivo = new String( Files.readAllBytes( tempFile.toPath( ) ) );
        assertEquals( pedido.generarTextoFactura( ), contenidoArchivo );
    }
}
