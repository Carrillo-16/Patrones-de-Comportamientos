package umg.edu.gt.proyecto;

import java.awt.Graphics;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class Iconos extends JPanel {
    private ImageIcon Imagen;
    
    public Iconos(){
        // Asignar imagen al atributo de clase
        Imagen = new ImageIcon(getClass().getResource("/Imagenes/UMG2025.jpg"));
        if (Imagen.getIconWidth() == -1) {
            System.out.println("La imagen NO se cargó correctamente");
        } else {
            System.out.println("La imagen se cargó correctamente");
        }
    };
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        System.out.println("Iconos - Tamaño: " + getWidth() + "x" + getHeight());
        // Dibuja la imagen adaptada al tamaño del panel
        if (Imagen != null) {
            g.drawImage(Imagen.getImage(), 0, 0, getWidth(), getHeight(), this);
        }
    }
}
