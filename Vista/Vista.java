package CatalogoMelodia.Vista;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Vista {
    public Melodia capturarMelodia() {
        Scanner tecado = new Scanner(System.in);
        System.out.println("Ingrese el nombre del melodia");
        String nombre = tecado.nextLine();
        System.out.println("Ingrese el compocitor de la melodia");
        String compositor = tecado.nextLine();
        System.out.println("Ingrese el año de la melodia");
        int año = tecado.nextInt();
        tecado.nextLine();
        System.out.println("Ingrese el genero de la melodia");
        String genero = tecado.nextLine();
        System.out.println("Ingrese el nombre del cantante de la melodia");
        String cantante = tecado.nextLine();
        System.out.println("Ingrese el precio de la melodia");
        double precio = tecado.nextDouble();
        tecado.nextLine();
        System.out.println("Ingrese el formato de la melodia");
        String formato = tecado.nextLine();

        Melodia melodia1 = new Melodia(nombre, compositor, año, genero, cantante, precio, formato);
        return melodia1;
    }

    public void exitoInsertar(boolean bandera) {
        String cadena = bandera ? "se agrego una nueva melodia" : "la melodia ya esta dentro de la collecion";
        System.out.println(cadena);
    }

    public void mostrarTodasLasMelodias(String cadenaMelodias) {
        System.out.println(cadenaMelodias);
    }

    public int mostrarMenu() {
        int op = 0;
        Scanner teclado = new Scanner(System.in);
        System.out.println("1. Ingrese una melodia");
        System.out.println("2. Mostrar todas las melodias");
        System.out.println("3. Mostrar la cantidad de canciones por Genero");
        System.out.println("4. Mostrar el numero de generos del arreglo");
        System.out.println("5. Mostar todas las canciones de un genero ");
        System.out.println("6. Mostar el precio total del arreglo");
        System.out.println("7. Eliminar melodia por nombre");
        System.out.println("8. mostrar todos cantantes");
        System.out.println("9. Mostrar tods los datos de una melodia");
        System.out.println("10 Corregir melodia");
        System.out.println("11. Mostrar canciones por cantante");
        System.out.println("12. Mostrar cantidad de cantantes");
        System.out.println("13. Salir");

        op = teclado.nextInt();
        return op;
    }

    public void mostrarHashMap(HashMap<String, Integer> hm) {
        for (String Genero : hm.keySet()) {
            Integer Valor = hm.get(Genero);
            System.out.println("Genero: " + Genero + " Valor: " + Valor);
        }
    }

    public String leeCdena(String cadena) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce el " + cadena);
        String cadena2 = teclado.nextLine();
        return cadena2;
    }

    public void mostrarHashSet(HashSet<String> hs) {
        for (String sh : hs) {
            System.out.println("GENERO:" + sh);
        }
    }

    public void moastarCancionesUnGenero(ArrayList<Melodia> canciones, String genero) {
        System.out.println("Todas las canciones del genero: " + genero);
        for (int i = 0; i < canciones.size(); i++) {
            System.out.println(canciones.get(i));
        }
    }

    public void mostrarPrecioTotal(double precioTotal) {
        System.out.println("El precio taltal de las cancionae es: " + precioTotal);
    }

    public void mostrarCancionesEliminadas(ArrayList<Melodia> canciones, String nombre) {
        System.out.println("Todas las caciones eliminadas con el nombre : " + nombre);
    }

    public void verHashSet(HashSet<String> hs) {
        for (String sh : hs) {
            System.out.println("Cantantes" + sh);
        }
    }

    public void moastarCancionesPorNombre(ArrayList<Melodia> canciones, String nombre) {
        System.out.println("Todas las canciones del genero: " + nombre);
        for (int i = 0; i < canciones.size(); i++) {
            System.out.println(canciones.get(i));
        }
    }

    public void mostrarCorreccion(boolean resultado) {
        if (resultado) {
            System.out.println("Melodia corregida correctamente");
        } else {
            System.out.println("No se encontro la melodia");
        }
    }
    
    // ========== MÉTODOS NUEVOS AGREGADOS ==========
    
    /**
     * NUEVO: Muestra las canciones de un cantante específico
     * Requerimiento 8: "Que melodías tiene un artista"
     */
    public void mostrarCancionesPorCantante(ArrayList<Melodia> canciones, String cantante) {
        System.out.println("--- CANCIONES DEL CANTANTE: " + cantante + " ---");
        if (canciones.isEmpty()) {
            System.out.println("No se encontraron canciones de este cantante");
        } else {
            for (Melodia cancion : canciones) {
                System.out.println(cancion);
            }
        }
    }
    
    /**
     * NUEVO: Muestra la cantidad total de cantantes distintos
     * Complemento Requerimiento 5: "De cuántos cantantes tienen melodías"
     */
    public void mostrarCantidadCantantes(int cantidad) {
        System.out.println("--- CANTIDAD DE CANTANTES EN LA COLECCION ---");
        System.out.println("Total de cantantes distintos: " + cantidad);
    }
}
