/*@author CARRILLO*/
package umg.edu.gt.proyecto;

import java.util.ArrayList;
import java.util.List;

// Interfaz del comando
interface Comando {
    void ejecutar();
}

// Clase que representa el "editor"
class EditorTexto {
    private String texto = "";

    public void escribir(String nuevoTexto) {
        texto += nuevoTexto;
    }
    
    public void setTexto(String texto) {
    this.texto = texto;
    }

    public void borrarUltimosCaracteres(int cantidad) {
        if (cantidad <= texto.length()) {
            texto = texto.substring(0, texto.length() - cantidad);
        } else {
            texto = "";
        }
    }

    public String obtenerTexto() {
        return texto;
    }
}

// Comando para escribir texto
class ComandoEscribir implements Comando {
    protected EditorTexto editor;
    protected String texto;

    public ComandoEscribir(EditorTexto editor, String texto) {
        this.editor = editor;
        this.texto = texto;
    }

    @Override
    public void ejecutar() {
        editor.escribir(texto);
    }
}

// Comando para borrar texto
class ComandoBorrar implements Comando {
    protected EditorTexto editor;
    protected int cantidad;

    public ComandoBorrar(EditorTexto editor, int cantidad) {
        this.editor = editor;
        this.cantidad = cantidad;
    }

    @Override
    public void ejecutar() {
        editor.borrarUltimosCaracteres(cantidad);
    }
}

// Gestor de comandos (historial)
class GestorComandos {
    protected List<Comando> historial = new ArrayList<>();
    protected List<String> historialDescripciones = new ArrayList<>();

    public void ejecutarComando(Comando comando) {
        comando.ejecutar();
        historial.add(comando);

        // Agregamos una descripción en texto para el historial
        if (comando instanceof ComandoEscribir) {
            ComandoEscribir ce = (ComandoEscribir) comando;
            historialDescripciones.add("Escribir: '" + ce.texto + "'");
        } else if (comando instanceof ComandoBorrar) {
            ComandoBorrar cb = (ComandoBorrar) comando;
            historialDescripciones.add("Borrar últimos " + cb.cantidad + " caracteres");
        } else {
            historialDescripciones.add("Comando desconocido");
        }
    }

    public List<Comando> obtenerHistorial() {
        return historial;
    }

    public List<String> obtenerDescripciones() {
        return historialDescripciones;
    }
}
