package CatalogoMelodia.Modelo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Catalogo {
    private ArrayList<Melodia> melodias;

    public Catalogo() {
        melodias = new ArrayList<>();
    }

    public boolean agregarMelodia(Melodia melodia) {
        boolean bandera = true;
        for (Melodia melodia1 : melodias) {
            if (melodia1.equals(melodia)) {
                bandera = false;
                break;
            } else bandera = true;
        }
        if (bandera) {
            melodias.add(melodia);
        }
        return bandera;
    }

    public String mostrarColeccion() {
        String cadena = null;
        for (Melodia melodia1 : melodias) {
            cadena += melodia1 + "\n";
        }
        return cadena;
    }

    /**
     * Metodo para saber la cantidad de melodias que tiene cada genero;
     * param
     * return HashMap
     */
    public HashMap cantidadGeneroMelodia() {
        HashMap<String, Integer> mapa = new HashMap();
        for (Melodia melodia : melodias) {
            if (!mapa.containsKey(melodia.getGenero())) {
                mapa.put(melodia.getGenero(), 1);
            } else {
                int valor = mapa.get(melodia.getGenero());
                valor++;
                mapa.put(melodia.getGenero(), valor);
            }
        }
        return mapa;
    }

    public HashSet recuperarTodosLosGeneros() {
        HashSet<String> hs = new HashSet();
        for (Melodia melodia : melodias) {
            hs.add(melodia.getGenero());
        }
        return hs;
    }

    public ArrayList<Melodia> obtenerMelodiasUnGenero(String genero) {
        ArrayList<Melodia> canciones = new ArrayList<>();
        for (Melodia melodia : melodias) {
            if (genero.equalsIgnoreCase(melodia.getGenero())) {
                canciones.add(melodia);
            }
        }
        return canciones;
    }

    public double obtenerPrecioTotal() {
        double precioTotal = 0;
        for (Melodia melodia : melodias) {
            precioTotal += melodia.getPrecio();
        }
        return precioTotal;
    }

    public ArrayList<Melodia> removercanciones(String nombre) {
        for (int i = 0; i < melodias.size(); i++) {
            Melodia m = melodias.get(i);
            if (nombre.equalsIgnoreCase(m.getNombre())) {
                melodias.remove(i);
                i--;
            }
        }
        return melodias;
    }

    public HashSet recuperarTodosLosCantantes() {
        HashSet<String> hs = new HashSet();
        for (Melodia melodia : melodias) {
            hs.add(melodia.getCantante());
        }
        return hs;
    }

    public ArrayList<Melodia> obtenerMelodiasPorNombre(String nombre) {
        ArrayList<Melodia> canciones = new ArrayList<>();
        for (Melodia melodia : melodias) {
            if (nombre.equalsIgnoreCase(melodia.getNombre())) {
                canciones.add(melodia);
            }
        }
        return canciones;
    }

    public boolean corregirMelodia(String nombre, Melodia nuevaMelodia){
        for(Melodia m : melodias){
            if(nombre.equalsIgnoreCase(m.getNombre())){
                m.setCompositor(nuevaMelodia.getCompositor());
                m.setAño(nuevaMelodia.getAño());
                m.setGenero(nuevaMelodia.getGenero());
                m.setCantante(nuevaMelodia.getCantante());
                m.setPrecio(nuevaMelodia.getPrecio());
                m.setFormato(nuevaMelodia.getFormato());
                return true;
            }
        }
        return false;
    }
    
    // ========== MÉTODOS NUEVOS AGREGADOS ==========
    
    /**
     * NUEVO: Obtiene todas las melodías de un cantante específico
     * Requerimiento 8: "Que melodías tiene un artista"
     */
    public ArrayList<Melodia> obtenerMelodiasPorCantante(String cantante) {
        ArrayList<Melodia> canciones = new ArrayList<>();
        for (Melodia melodia : melodias) {
            if (cantante.equalsIgnoreCase(melodia.getCantante())) {
                canciones.add(melodia);
            }
        }
        return canciones;
    }
    
    /**
     * NUEVO: Obtiene el número total de cantantes distintos
     * Complemento Requerimiento 5: "De cuántos cantantes tienen melodías"
     */
    public int obtenerCantidadCantantes() {
        return recuperarTodosLosCantantes().size();
    }
}