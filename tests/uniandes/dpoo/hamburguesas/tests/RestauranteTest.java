package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.lang.reflect.Field;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.excepciones.IngredienteRepetidoException;
import uniandes.dpoo.hamburguesas.excepciones.NoHayPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.excepciones.ProductoFaltanteException;
import uniandes.dpoo.hamburguesas.excepciones.ProductoRepetidoException;
import uniandes.dpoo.hamburguesas.excepciones.YaHayUnPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import uniandes.dpoo.hamburguesas.mundo.Restaurante;

public class RestauranteTest
{
    private static final String DATA_PATH = "./data/";

    private Restaurante restaurante;

    @BeforeAll
    static void setUpClass( )
    {
        new File( "./facturas/" ).mkdirs( );
    }

    @BeforeEach
    void setUp( ) throws Exception
    {
        Field field = Pedido.class.getDeclaredField( "numeroPedidos" );
        field.setAccessible( true );
        field.setInt( null, 0 );

        restaurante = new Restaurante( );
    }

    @AfterEach
    void tearDown( ) throws Exception
    {
    }

    // ---- Estado inicial ----

    @Test
    void testEstadoInicialPedidoEnCursoEsNull( )
    {
        assertNull( restaurante.getPedidoEnCurso( ), "Inicialmente no debe haber pedido en curso" );
    }

    @Test
    void testEstadoInicialPedidosVacio( )
    {
        assertEquals( 0, restaurante.getPedidos( ).size( ), "Inicialmente la lista de pedidos debe estar vacía" );
    }

    @Test
    void testEstadoInicialMenuBaseVacio( )
    {
        assertEquals( 0, restaurante.getMenuBase( ).size( ), "Inicialmente el menú base debe estar vacío" );
    }

    @Test
    void testEstadoInicialMenuCombosVacio( )
    {
        assertEquals( 0, restaurante.getMenuCombos( ).size( ), "Inicialmente el menú de combos debe estar vacío" );
    }

    @Test
    void testEstadoInicialIngredientesVacio( )
    {
        assertEquals( 0, restaurante.getIngredientes( ).size( ), "Inicialmente la lista de ingredientes debe estar vacía" );
    }

    // ---- cargarInformacionRestaurante ----

    @Test
    void testCargarInformacionConArchivosTest( ) throws Exception
    {
        restaurante.cargarInformacionRestaurante(
                new File( DATA_PATH + "test_ingredientes.txt" ),
                new File( DATA_PATH + "test_menu.txt" ),
                new File( DATA_PATH + "test_combos.txt" ) );

        assertEquals( 3, restaurante.getIngredientes( ).size( ), "Deben cargarse 3 ingredientes" );
        assertEquals( 3, restaurante.getMenuBase( ).size( ), "Deben cargarse 3 productos base" );
        assertEquals( 1, restaurante.getMenuCombos( ).size( ), "Debe cargarse 1 combo" );
    }

    @Test
    void testCargarInformacionConArchivosReales( ) throws Exception
    {
        restaurante.cargarInformacionRestaurante(
                new File( DATA_PATH + "ingredientes.txt" ),
                new File( DATA_PATH + "menu.txt" ),
                new File( DATA_PATH + "combos.txt" ) );

        assertEquals( 15, restaurante.getIngredientes( ).size( ), "Deben cargarse 15 ingredientes" );
        assertEquals( 22, restaurante.getMenuBase( ).size( ), "Deben cargarse 22 productos base" );
        assertEquals( 4, restaurante.getMenuCombos( ).size( ), "Deben cargarse 4 combos" );
    }

    @Test
    void testCargarInformacionNombresIngredientesCorrectos( ) throws Exception
    {
        restaurante.cargarInformacionRestaurante(
                new File( DATA_PATH + "test_ingredientes.txt" ),
                new File( DATA_PATH + "test_menu.txt" ),
                new File( DATA_PATH + "test_combos.txt" ) );

        assertEquals( "lechuga", restaurante.getIngredientes( ).get( 0 ).getNombre( ) );
        assertEquals( 1000, restaurante.getIngredientes( ).get( 0 ).getCostoAdicional( ) );
    }

    @Test
    void testCargarInformacionNombresProductosCorrectos( ) throws Exception
    {
        restaurante.cargarInformacionRestaurante(
                new File( DATA_PATH + "test_ingredientes.txt" ),
                new File( DATA_PATH + "test_menu.txt" ),
                new File( DATA_PATH + "test_combos.txt" ) );

        ProductoMenu primero = restaurante.getMenuBase( ).get( 0 );
        assertEquals( "corral", primero.getNombre( ) );
        assertEquals( 14000, primero.getPrecio( ) );
    }

    @Test
    void testCargarInformacionNombreComboCorrector( ) throws Exception
    {
        restaurante.cargarInformacionRestaurante(
                new File( DATA_PATH + "test_ingredientes.txt" ),
                new File( DATA_PATH + "test_menu.txt" ),
                new File( DATA_PATH + "test_combos.txt" ) );

        assertEquals( "combo corral", restaurante.getMenuCombos( ).get( 0 ).getNombre( ) );
    }

    @Test
    void testCargarIngredientesRepetidosLanzaExcepcion( )
    {
        assertThrows( IngredienteRepetidoException.class, ( ) ->
        {
            restaurante.cargarInformacionRestaurante(
                    new File( DATA_PATH + "test_ingredientes_repetidos.txt" ),
                    new File( DATA_PATH + "test_menu.txt" ),
                    new File( DATA_PATH + "test_combos.txt" ) );
        } );
    }

    @Test
    void testCargarProductosRepetidosLanzaExcepcion( )
    {
        assertThrows( ProductoRepetidoException.class, ( ) ->
        {
            restaurante.cargarInformacionRestaurante(
                    new File( DATA_PATH + "test_ingredientes.txt" ),
                    new File( DATA_PATH + "test_productos_repetidos.txt" ),
                    new File( DATA_PATH + "test_combos.txt" ) );
        } );
    }

    @Test
    void testCargarCombosRepetidosLanzaExcepcion( )
    {
        assertThrows( ProductoRepetidoException.class, ( ) ->
        {
            restaurante.cargarInformacionRestaurante(
                    new File( DATA_PATH + "test_ingredientes.txt" ),
                    new File( DATA_PATH + "test_menu.txt" ),
                    new File( DATA_PATH + "test_combos_repetidos.txt" ) );
        } );
    }

    @Test
    void testCargarCombosConProductoFaltanteLanzaExcepcion( )
    {
        assertThrows( ProductoFaltanteException.class, ( ) ->
        {
            restaurante.cargarInformacionRestaurante(
                    new File( DATA_PATH + "test_ingredientes.txt" ),
                    new File( DATA_PATH + "test_menu.txt" ),
                    new File( DATA_PATH + "test_combos_faltante.txt" ) );
        } );
    }

    // ---- iniciarPedido ----

    @Test
    void testIniciarPedidoCreaElPedidoEnCurso( ) throws Exception
    {
        assertNull( restaurante.getPedidoEnCurso( ) );
        restaurante.iniciarPedido( "Juan Perez", "Calle 1" );
        assertNotNull( restaurante.getPedidoEnCurso( ), "Debe haber un pedido en curso tras iniciar uno" );
    }

    @Test
    void testIniciarPedidoAsignaNombreCliente( ) throws Exception
    {
        restaurante.iniciarPedido( "Juan Perez", "Calle 1" );
        assertEquals( "Juan Perez", restaurante.getPedidoEnCurso( ).getNombreCliente( ) );
    }

    @Test
    void testIniciarPedidoConPedidoYaEnCursoLanzaExcepcion( ) throws Exception
    {
        restaurante.iniciarPedido( "Juan Perez", "Calle 1" );
        assertThrows( YaHayUnPedidoEnCursoException.class, ( ) ->
        {
            restaurante.iniciarPedido( "Maria Lopez", "Calle 2" );
        } );
    }

    @Test
    void testIniciarPedidoConPedidoEnCursoMantieneClienteOriginal( ) throws Exception
    {
        restaurante.iniciarPedido( "Juan Perez", "Calle 1" );
        try
        {
            restaurante.iniciarPedido( "Maria Lopez", "Calle 2" );
        }
        catch( YaHayUnPedidoEnCursoException e )
        {
            // Se espera la excepción
        }
        assertEquals( "Juan Perez", restaurante.getPedidoEnCurso( ).getNombreCliente( ),
                "El pedido original no debe cambiar tras intento fallido" );
    }

    // ---- cerrarYGuardarPedido ----

    @Test
    void testCerrarPedidoSinPedidoEnCursoLanzaExcepcion( )
    {
        assertThrows( NoHayPedidoEnCursoException.class, ( ) ->
        {
            restaurante.cerrarYGuardarPedido( );
        } );
    }

    @Test
    void testCerrarPedidoEstablecePedidoEnCursoNull( ) throws Exception
    {
        restaurante.iniciarPedido( "Juan Perez", "Calle 1" );
        restaurante.cerrarYGuardarPedido( );
        assertNull( restaurante.getPedidoEnCurso( ), "Tras cerrar el pedido, el pedido en curso debe ser null" );
    }

    @Test
    void testCerrarPedidoAgregaPedidoALaLista( ) throws Exception
    {
        restaurante.iniciarPedido( "Juan Perez", "Calle 1" );
        assertEquals( 0, restaurante.getPedidos( ).size( ) );
        restaurante.cerrarYGuardarPedido( );
        assertEquals( 1, restaurante.getPedidos( ).size( ), "El pedido debe quedar en la lista de pedidos cerrados" );
    }

    @Test
    void testCerrarPedidoGuardaArchivoDeFactura( ) throws Exception
    {
        restaurante.iniciarPedido( "Juan Perez", "Calle 1" );
        int idPedido = restaurante.getPedidoEnCurso( ).getIdPedido( );
        restaurante.cerrarYGuardarPedido( );

        File facturaFile = new File( "./facturas/factura_" + idPedido + ".txt" );
        assertTrue( facturaFile.exists( ), "El archivo de factura debe crearse al cerrar el pedido" );
    }

    @Test
    void testCerrarPedidoConservaClienteEnLista( ) throws Exception
    {
        restaurante.iniciarPedido( "Juan Perez", "Calle 1" );
        restaurante.cerrarYGuardarPedido( );
        assertEquals( "Juan Perez", restaurante.getPedidos( ).get( 0 ).getNombreCliente( ) );
    }

    @Test
    void testMultiplesPedidosCerrados( ) throws Exception
    {
        restaurante.iniciarPedido( "Cliente 1", "Dir 1" );
        restaurante.cerrarYGuardarPedido( );

        restaurante.iniciarPedido( "Cliente 2", "Dir 2" );
        restaurante.cerrarYGuardarPedido( );

        restaurante.iniciarPedido( "Cliente 3", "Dir 3" );
        restaurante.cerrarYGuardarPedido( );

        assertEquals( 3, restaurante.getPedidos( ).size( ), "Deben registrarse 3 pedidos cerrados" );
        assertEquals( "Cliente 1", restaurante.getPedidos( ).get( 0 ).getNombreCliente( ) );
        assertEquals( "Cliente 2", restaurante.getPedidos( ).get( 1 ).getNombreCliente( ) );
        assertEquals( "Cliente 3", restaurante.getPedidos( ).get( 2 ).getNombreCliente( ) );
    }

    @Test
    void testPuedoIniciarNuevoPedidoTrasCompletar( ) throws Exception
    {
        restaurante.iniciarPedido( "Cliente 1", "Dir 1" );
        restaurante.cerrarYGuardarPedido( );
        restaurante.iniciarPedido( "Cliente 2", "Dir 2" );
        assertNotNull( restaurante.getPedidoEnCurso( ) );
        assertEquals( "Cliente 2", restaurante.getPedidoEnCurso( ).getNombreCliente( ) );
    }
}
