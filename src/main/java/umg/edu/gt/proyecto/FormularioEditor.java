/*@author CARRILLO*/
package umg.edu.gt.proyecto;

import javax.swing.SwingUtilities;

public class FormularioEditor extends javax.swing.JFrame {
    // Instancia del editor y gestor de comandos
    private EditorTexto editor = new EditorTexto();
    private GestorComandos gestorComandos = new GestorComandos();
    private HistorialAcciones historialAcciones = new HistorialAcciones();
    private GestorMementos gestorMementos = new GestorMementos();
    private EditorConMemento editorMemento = new EditorConMemento();    

    
    public FormularioEditor() {
        setUndecorated(true);
        initComponents();        
        this.setLocationRelativeTo(null);               
        
        //Apartado de Imagen en Panel Log
        UMG.setPreferredSize(new java.awt.Dimension(200, 53));        
        SwingUtilities.invokeLater(() -> {
            System.out.println("LogoRegistro size: " + UMG.getWidth() + "x" + UMG.getHeight());
            CargarLogo();
        });        
        
    }
    
    private void CargarLogo() {
        Iconos LogoPanel = new Iconos();
        LogoPanel.setOpaque(false);
    
        // Usa layout de borde
        UMG.removeAll();
        UMG.setLayout(new java.awt.BorderLayout());
        UMG.add(LogoPanel, java.awt.BorderLayout.CENTER);
        UMG.revalidate();
        UMG.repaint(); 
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PanelComando = new javax.swing.JPanel();
        BotonBorrar = new javax.swing.JButton();
        BotonEscribir = new javax.swing.JButton();
        TituloTextoActual = new javax.swing.JLabel();
        EntradaTexto = new javax.swing.JTextField();
        TextoActual = new javax.swing.JLabel();
        TituloTextoNuevo = new javax.swing.JLabel();
        TituloAcciones = new javax.swing.JLabel();
        PanelTitulo = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        PanelIterador = new javax.swing.JPanel();
        TituloHistorial = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        HistorialAcciones = new javax.swing.JTextArea();
        BotonHistorial = new javax.swing.JButton();
        PanelMememto = new javax.swing.JPanel();
        TituloHistorial1 = new javax.swing.JLabel();
        BotonGuardar = new javax.swing.JButton();
        BotonDeshacer = new javax.swing.JButton();
        UMG = new javax.swing.JPanel();
        PanelTemplateMethod = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        BotonMayusculas = new javax.swing.JButton();
        BotonMinusculas = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(204, 204, 204));

        PanelComando.setBackground(new java.awt.Color(255, 255, 255));
        PanelComando.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.black, java.awt.Color.lightGray));

        BotonBorrar.setBackground(new java.awt.Color(51, 51, 255));
        BotonBorrar.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        BotonBorrar.setForeground(new java.awt.Color(255, 255, 255));
        BotonBorrar.setText("BORRAR");
        BotonBorrar.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.black, java.awt.Color.darkGray));
        BotonBorrar.setBorderPainted(false);
        BotonBorrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BotonBorrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BotonBorrarMouseClicked(evt);
            }
        });
        BotonBorrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonBorrarActionPerformed(evt);
            }
        });

        BotonEscribir.setBackground(new java.awt.Color(51, 51, 255));
        BotonEscribir.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        BotonEscribir.setForeground(new java.awt.Color(255, 255, 255));
        BotonEscribir.setText("GRABAR");
        BotonEscribir.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.black, java.awt.Color.darkGray));
        BotonEscribir.setBorderPainted(false);
        BotonEscribir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BotonEscribir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BotonEscribirMouseClicked(evt);
            }
        });
        BotonEscribir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonEscribirActionPerformed(evt);
            }
        });

        TituloTextoActual.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        TituloTextoActual.setLabelFor(PanelComando);
        TituloTextoActual.setText("Texto Actual:");

        EntradaTexto.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        EntradaTexto.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.gray, null));

        TextoActual.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        TextoActual.setLabelFor(PanelComando);
        TextoActual.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.gray, new java.awt.Color(204, 204, 204)));

        TituloTextoNuevo.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        TituloTextoNuevo.setLabelFor(PanelComando);
        TituloTextoNuevo.setText("Texto Nuevo:");

        TituloAcciones.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        TituloAcciones.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TituloAcciones.setLabelFor(PanelComando);
        TituloAcciones.setText("ACCIONES");

        javax.swing.GroupLayout PanelComandoLayout = new javax.swing.GroupLayout(PanelComando);
        PanelComando.setLayout(PanelComandoLayout);
        PanelComandoLayout.setHorizontalGroup(
            PanelComandoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelComandoLayout.createSequentialGroup()
                .addGap(85, 85, 85)
                .addComponent(BotonEscribir, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(BotonBorrar, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(74, 74, 74))
            .addGroup(PanelComandoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelComandoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelComandoLayout.createSequentialGroup()
                        .addGroup(PanelComandoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(EntradaTexto, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(TextoActual, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(PanelComandoLayout.createSequentialGroup()
                                .addGroup(PanelComandoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(TituloTextoNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TituloTextoActual, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addGroup(PanelComandoLayout.createSequentialGroup()
                        .addComponent(TituloAcciones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())))
        );
        PanelComandoLayout.setVerticalGroup(
            PanelComandoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelComandoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(TituloAcciones, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TituloTextoActual)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TextoActual, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(TituloTextoNuevo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(EntradaTexto, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(PanelComandoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BotonBorrar, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BotonEscribir, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        PanelTitulo.setBackground(new java.awt.Color(255, 255, 255));
        PanelTitulo.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.black, java.awt.Color.darkGray));

        jLabel1.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setLabelFor(PanelTitulo);
        jLabel1.setText("PATRONES DE COMPORTAMIENTO");

        jButton1.setBackground(new java.awt.Color(57, 57, 255));
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("FINALIZAR");
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PanelTituloLayout = new javax.swing.GroupLayout(PanelTitulo);
        PanelTitulo.setLayout(PanelTituloLayout);
        PanelTituloLayout.setHorizontalGroup(
            PanelTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelTituloLayout.createSequentialGroup()
                .addGap(212, 212, 212)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 78, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );
        PanelTituloLayout.setVerticalGroup(
            PanelTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelTituloLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 84, Short.MAX_VALUE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        PanelIterador.setBackground(new java.awt.Color(255, 255, 255));
        PanelIterador.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.black, java.awt.Color.gray));

        TituloHistorial.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        TituloHistorial.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TituloHistorial.setLabelFor(PanelComando);
        TituloHistorial.setText("HISTORIAL");

        HistorialAcciones.setColumns(20);
        HistorialAcciones.setRows(5);
        jScrollPane1.setViewportView(HistorialAcciones);

        BotonHistorial.setBackground(new java.awt.Color(51, 51, 255));
        BotonHistorial.setForeground(new java.awt.Color(255, 255, 255));
        BotonHistorial.setText("VER HISTORIAL");
        BotonHistorial.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        BotonHistorial.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BotonHistorial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonHistorialActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PanelIteradorLayout = new javax.swing.GroupLayout(PanelIterador);
        PanelIterador.setLayout(PanelIteradorLayout);
        PanelIteradorLayout.setHorizontalGroup(
            PanelIteradorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelIteradorLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelIteradorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(TituloHistorial, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1))
                .addContainerGap())
            .addGroup(PanelIteradorLayout.createSequentialGroup()
                .addGap(143, 143, 143)
                .addComponent(BotonHistorial, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PanelIteradorLayout.setVerticalGroup(
            PanelIteradorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelIteradorLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(TituloHistorial, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BotonHistorial, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        PanelMememto.setBackground(new java.awt.Color(255, 255, 255));
        PanelMememto.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.black, java.awt.Color.gray));

        TituloHistorial1.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        TituloHistorial1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TituloHistorial1.setLabelFor(PanelComando);
        TituloHistorial1.setText("ESTADOS");

        BotonGuardar.setBackground(new java.awt.Color(51, 51, 255));
        BotonGuardar.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        BotonGuardar.setForeground(new java.awt.Color(255, 255, 255));
        BotonGuardar.setText("GUARDAR");
        BotonGuardar.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.black, java.awt.Color.darkGray));
        BotonGuardar.setBorderPainted(false);
        BotonGuardar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BotonGuardar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BotonGuardarMouseClicked(evt);
            }
        });
        BotonGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonGuardarActionPerformed(evt);
            }
        });

        BotonDeshacer.setBackground(new java.awt.Color(51, 51, 255));
        BotonDeshacer.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        BotonDeshacer.setForeground(new java.awt.Color(255, 255, 255));
        BotonDeshacer.setText("DESHACER");
        BotonDeshacer.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.black, java.awt.Color.darkGray));
        BotonDeshacer.setBorderPainted(false);
        BotonDeshacer.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BotonDeshacer.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BotonDeshacerMouseClicked(evt);
            }
        });
        BotonDeshacer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonDeshacerActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PanelMememtoLayout = new javax.swing.GroupLayout(PanelMememto);
        PanelMememto.setLayout(PanelMememtoLayout);
        PanelMememtoLayout.setHorizontalGroup(
            PanelMememtoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelMememtoLayout.createSequentialGroup()
                .addGap(79, 79, 79)
                .addComponent(BotonGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(BotonDeshacer, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(78, 78, 78))
            .addGroup(PanelMememtoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(TituloHistorial1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        PanelMememtoLayout.setVerticalGroup(
            PanelMememtoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelMememtoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(TituloHistorial1, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PanelMememtoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BotonGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BotonDeshacer, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout UMGLayout = new javax.swing.GroupLayout(UMG);
        UMG.setLayout(UMGLayout);
        UMGLayout.setHorizontalGroup(
            UMGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        UMGLayout.setVerticalGroup(
            UMGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        PanelTemplateMethod.setBackground(new java.awt.Color(255, 255, 255));
        PanelTemplateMethod.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.black, java.awt.Color.gray));

        jLabel2.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("CONVERTIR TEXTO");

        BotonMayusculas.setBackground(new java.awt.Color(51, 51, 255));
        BotonMayusculas.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        BotonMayusculas.setForeground(new java.awt.Color(255, 255, 255));
        BotonMayusculas.setText("MAYUSCULAS");
        BotonMayusculas.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BotonMayusculas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonMayusculasActionPerformed(evt);
            }
        });

        BotonMinusculas.setBackground(new java.awt.Color(51, 51, 255));
        BotonMinusculas.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        BotonMinusculas.setForeground(new java.awt.Color(255, 255, 255));
        BotonMinusculas.setText("MINUSCULAS");
        BotonMinusculas.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BotonMinusculas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonMinusculasActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PanelTemplateMethodLayout = new javax.swing.GroupLayout(PanelTemplateMethod);
        PanelTemplateMethod.setLayout(PanelTemplateMethodLayout);
        PanelTemplateMethodLayout.setHorizontalGroup(
            PanelTemplateMethodLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelTemplateMethodLayout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addComponent(BotonMayusculas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 68, Short.MAX_VALUE)
                .addComponent(BotonMinusculas)
                .addGap(50, 50, 50))
            .addGroup(PanelTemplateMethodLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        PanelTemplateMethodLayout.setVerticalGroup(
            PanelTemplateMethodLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelTemplateMethodLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(PanelTemplateMethodLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BotonMayusculas, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BotonMinusculas, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(26, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PanelTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(PanelMememto, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(PanelComando, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(PanelTemplateMethod, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(UMG, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(PanelIterador, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(PanelTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(PanelComando, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(PanelIterador, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(UMG, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(PanelMememto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(PanelTemplateMethod, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 82, Short.MAX_VALUE)))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BotonBorrarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BotonBorrarMouseClicked
      
    }//GEN-LAST:event_BotonBorrarMouseClicked

    private void BotonEscribirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BotonEscribirMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_BotonEscribirMouseClicked

    private void BotonEscribirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonEscribirActionPerformed
         String texto = EntradaTexto.getText();

        if (!texto.isEmpty()) {
            ComandoEscribir comando = new ComandoEscribir(editor, texto);
            gestorComandos.ejecutarComando(comando);
            historialAcciones.agregarAccion("Escribir: '" + texto + "'");
            EntradaTexto.setText("");
            TextoActual.setText(editor.obtenerTexto());
            
            MementoTexto memento = editorMemento.guardarEstado();
            gestorMementos.guardarMemento(memento);
            editorMemento.escribir(editor.obtenerTexto());
        }
        
    }//GEN-LAST:event_BotonEscribirActionPerformed

    private void BotonBorrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonBorrarActionPerformed
        ComandoBorrar comando = new ComandoBorrar(editor, 5); // Borrar últimos 5 caracteres
        gestorComandos.ejecutarComando(comando);
        historialAcciones.agregarAccion("Borrar últimos 5 caracteres");
        TextoActual.setText(editor.obtenerTexto());                
    }//GEN-LAST:event_BotonBorrarActionPerformed

    private void BotonHistorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonHistorialActionPerformed
        IteradorHistorial iterador = historialAcciones.crearIterador();
        StringBuilder historialTexto = new StringBuilder();

        while (iterador.tieneSiguiente()) {
            historialTexto.append(iterador.siguiente()).append("\n");
        }

        HistorialAcciones.setText(historialTexto.toString());
    }//GEN-LAST:event_BotonHistorialActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void BotonGuardarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BotonGuardarMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_BotonGuardarMouseClicked

    private void BotonGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonGuardarActionPerformed
        String nuevoTexto = EntradaTexto.getText();          // Captura lo que el usuario escribió
        editorMemento.escribir(nuevoTexto);                  // Lo guarda en el editor

        MementoTexto memento = editorMemento.guardarEstado(); // Se guarda el estado actual
        gestorMementos.guardarMemento(memento);               // Se almacena en el historial        
        TextoActual.setText("Texto guardado: " + editorMemento.obtenerTexto());
        historialAcciones.agregarAccion("Guardó texto manualmente: '" + editorMemento.obtenerTexto() + "'");
    }//GEN-LAST:event_BotonGuardarActionPerformed

    private void BotonDeshacerMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BotonDeshacerMouseClicked
        
    }//GEN-LAST:event_BotonDeshacerMouseClicked

    private void BotonDeshacerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonDeshacerActionPerformed
        MementoTexto estadoAnterior = gestorMementos.deshacer();// Recupera el memento
        editorMemento.restaurarEstado(estadoAnterior);// Lo aplica al editorMemento
        String textoRestaurado = editorMemento.obtenerTexto();// Obtener el texto restaurado
        editor.setTexto(textoRestaurado);// ← IMPORTANTE: Sincroniza con editor principal
        TextoActual.setText("Texto actual: " + textoRestaurado);
        historialAcciones.agregarAccion("Deshizo cambios, restauró a: '" + textoRestaurado + "'");
    }//GEN-LAST:event_BotonDeshacerActionPerformed

    private void BotonMayusculasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonMayusculasActionPerformed
        FormateadorTexto formateador = new FormateadorMayusculas();
        String textoFormateado = formateador.formatear(editor.obtenerTexto());
        editor.setTexto(textoFormateado);
        TextoActual.setText(textoFormateado);

        historialAcciones.agregarAccion("Formateó a mayúsculas");

        // Guardar en memento
        editorMemento.escribir(textoFormateado);
        gestorMementos.guardarMemento(editorMemento.guardarEstado());
    }//GEN-LAST:event_BotonMayusculasActionPerformed

    private void BotonMinusculasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonMinusculasActionPerformed
        FormateadorTexto formateador = new FormateadorMinusculas();
        String textoFormateado = formateador.formatear(editor.obtenerTexto());
        editor.setTexto(textoFormateado);
        TextoActual.setText(textoFormateado);

        historialAcciones.agregarAccion("Formateó a minúsculas");

        // Guardar en memento
        editorMemento.escribir(textoFormateado);
        gestorMementos.guardarMemento(editorMemento.guardarEstado());
    }//GEN-LAST:event_BotonMinusculasActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FormularioEditor.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormularioEditor.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormularioEditor.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormularioEditor.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormularioEditor().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BotonBorrar;
    private javax.swing.JButton BotonDeshacer;
    private javax.swing.JButton BotonEscribir;
    private javax.swing.JButton BotonGuardar;
    private javax.swing.JButton BotonHistorial;
    private javax.swing.JButton BotonMayusculas;
    private javax.swing.JButton BotonMinusculas;
    private javax.swing.JTextField EntradaTexto;
    private javax.swing.JTextArea HistorialAcciones;
    private javax.swing.JPanel PanelComando;
    private javax.swing.JPanel PanelIterador;
    private javax.swing.JPanel PanelMememto;
    private javax.swing.JPanel PanelTemplateMethod;
    private javax.swing.JPanel PanelTitulo;
    private javax.swing.JLabel TextoActual;
    private javax.swing.JLabel TituloAcciones;
    private javax.swing.JLabel TituloHistorial;
    private javax.swing.JLabel TituloHistorial1;
    private javax.swing.JLabel TituloTextoActual;
    private javax.swing.JLabel TituloTextoNuevo;
    private javax.swing.JPanel UMG;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
