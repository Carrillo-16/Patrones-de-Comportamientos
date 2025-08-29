/*@author CARRILLO*/
package umg.edu.gt.proyecto;

import java.util.ArrayList;
import java.util.List;

// Iterador personalizado
class IteradorHistorial {
    private List<String> historial;
    private int posicionActual = 0;

    public IteradorHistorial(List<String> historial) {
        this.historial = historial;
    }

    public boolean tieneSiguiente() {
        return posicionActual < historial.size();
    }

    public String siguiente() {
        return historial.get(posicionActual++);
    }

    public void reiniciar() {
        posicionActual = 0;
    }
}

// Contenedor del historial
class HistorialAcciones {
    protected List<String> acciones = new ArrayList<>();

    public void agregarAccion(String accion) {
        acciones.add(accion);
    }

    public IteradorHistorial crearIterador() {
        return new IteradorHistorial(acciones);
    }

    public List<String> obtenerAcciones() {
        return acciones;
    }
}
