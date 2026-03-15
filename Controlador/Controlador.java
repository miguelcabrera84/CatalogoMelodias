package CatalogoMelodia.Controlador;

import CatalogoMelodia.Modelo.*;
import CatalogoMelodia.Vista.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Controlador {
    private Catalogo modelo;
    private Vista vista;

    public Controlador(Catalogo melodia, Vista vista){
        this.modelo = melodia;
        this.vista = vista;
    }
    
    public void insertarNuevaMelodia(){
        Melodia melodia = vista.capturarMelodia();
        boolean bandera = modelo.agregarMelodia(melodia);
        vista.exitoInsertar(bandera);
    }
    
    public void mostrarMelodias(){
        String cadena = modelo.mostrarColeccion();
        vista.mostrarTodasLasMelodias(cadena);
    }
    
    public void iniciar(){
        int opcion;
        do{
            opcion = vista.mostrarMenu();
            switch(opcion){
                case 1:
                    insertarNuevaMelodia();
                    break;
                case 2:
                    mostrarMelodias();
                    break;
                case 3:
                    mostrarCantidadGenero();
                    break;
                case 4:
                    mostarGeneroColeccion();
                    break;
                case 5:
                    mostrarTodasDeUnGenero();
                    break;
                case 6:
                    precioTotal();
                    break;
                case 7:
                    mostrarEliminacion();
                    break;
                case 8:
                    mostarGeneroColeccion();
                    break;
                case 9:
                    mostrarTodasMelodiasPorNombre();
                    break;
                case 10:
                    corregirMelodia();
                    break;
                case 11:
                    mostrarTodasMelodiasPorCantante();
                    break;
                case 12:
                    mostrarCantidadCantantes();
                    break;
                case 13:
                    System.out.println("ADIOS");
                    break;
                default:
                    System.out.println("OPCION NO VALIDA");
                    break;
            }
        } while (opcion != 13);
    }
    
    public void mostrarCantidadGenero(){
        HashMap hm = modelo.cantidadGeneroMelodia();
        vista.mostrarHashMap(hm);
    }
    
    public void mostarGeneroColeccion(){
        HashSet hs = modelo.recuperarTodosLosGeneros();
        vista.mostrarHashSet(hs);
    }
    
    public void mostrarTodasDeUnGenero(){
        String genero = vista.leeCadena("Genero");
        ArrayList<Melodia> canciones = modelo.obtenerMelodiasUnGenero(genero);
        vista.moastarCancionesUnGenero(canciones, genero);
    }
    
    public void precioTotal(){
        double valor = modelo.obtenerPrecioTotal();
        vista.mostrarPrecioTotal(valor);
    }
    
    public void mostrarEliminacion(){
        String nombre = vista.leeCadena("nombre");
        ArrayList<Melodia> canciones = modelo.removercanciones(nombre);
        vista.mostrarCancionesEliminadas(canciones, nombre);
    }
    
    public void mostarGeneroColeccion1(){
        HashSet hs= modelo.recuperarTodosLosGeneros();
        vista.mostrarHashSet(hs);
}
    
    public void mostrarTodasMelodiasPorNombre(){
        String nombre = vista.leeCadena("Nombre");
        ArrayList<Melodia> canciones = modelo.obtenerMelodiasPorNombre(nombre);
        vista.moastarCancionesPorNombre(canciones, nombre);
    }
    
    public void corregirMelodia(){
        String nombre = vista.leeCadena("nombre de la melodia a corregir");
        Melodia nueva = vista.capturarMelodia();
        boolean resultado = modelo.corregirMelodia(nombre, nueva);
        vista.mostrarCorreccion(resultado);
    }
    
    public void mostrarTodasMelodiasPorCantante(){
        String cantante = vista.leeCadena("cantante");
        ArrayList<Melodia> canciones = modelo.obtenerMelodiasPorCantante(cantante);
        vista.mostrarCancionesPorCantante(canciones, cantante);
    }
    
    public void mostrarCantidadCantantes(){
        int cantidad = modelo.obtenerCantidadCantantes();
        vista.mostrarCantidadCantantes(cantidad);
    }
}