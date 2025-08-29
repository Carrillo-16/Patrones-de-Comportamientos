/*@author CARRILLO*/
package umg.edu.gt.proyecto;

import java.util.Stack;

// Clase que representa el estado guardado
class MementoTexto {
    private String estado;

    public MementoTexto(String estado) {
        this.estado = estado;
    }

    public String obtenerEstado() {
        return estado;
    }
}

// Editor que puede guardar y restaurar su estado
class EditorConMemento {
    private String texto = "";

    public void escribir(String nuevoTexto) {
        texto += nuevoTexto;
    }

    public void restaurarEstado(MementoTexto memento) {
        this.texto = memento.obtenerEstado();
    }

    public MementoTexto guardarEstado() {
        return new MementoTexto(texto);
    }

    public String obtenerTexto() {
        return texto;
    }
}

// Guardián del estado (Caretaker)
class GestorMementos {
    private Stack<MementoTexto> pilaEstados = new Stack<>();

    public void guardarMemento(MementoTexto memento) {
        pilaEstados.push(memento);
    }

    public MementoTexto deshacer() {
        if (!pilaEstados.isEmpty()) {
            pilaEstados.pop(); // Quitamos el actual
            if (!pilaEstados.isEmpty()) {
                return pilaEstados.peek(); // Devolvemos el anterior
            }
        }
        return new MementoTexto(""); // Vacío si no hay estados previos
    }
}
