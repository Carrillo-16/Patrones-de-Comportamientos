/*@author CARRILLO*/
package umg.edu.gt.proyecto;

// Clase abstracta que define el método plantilla
abstract class FormateadorTexto {
    public final String formatear(String texto) {
        String textoPreparado = preparar(texto);
        String textoFormateado = aplicarFormato(textoPreparado);
        return finalizar(textoFormateado);
    }

    protected String preparar(String texto) {
        return texto.trim(); // Eliminar espacios al inicio y final
    }

    protected abstract String aplicarFormato(String texto);

    protected String finalizar(String texto) {
        return texto; // Por defecto no hace nada extra
    }
}

// Formateador concreto: convierte a mayúsculas
class FormateadorMayusculas extends FormateadorTexto {
    @Override
    protected String aplicarFormato(String texto) {
        return texto.toUpperCase();
    }
}

// Formateador concreto: convierte a minúsculas
class FormateadorMinusculas extends FormateadorTexto {
    @Override
    protected String aplicarFormato(String texto) {
        return texto.toLowerCase();
    }
}
