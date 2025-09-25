/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package iu;

import java.awt.event.ActionEvent;
import java.util.Arrays;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.SpinnerNumberModel;
import modelos.Carrera;
import modelos.Materia;
import modelos.PlanDeEstudio;

/**
 *
 * @author mende
 */
public class AltaCarreraPanel extends javax.swing.JPanel {

   
    // Modelos de listas
    private final DefaultListModel<Materia> modeloDisponibles = new DefaultListModel<>();
    private final DefaultListModel<Materia> modeloObligatorias = new DefaultListModel<>();
    private final DefaultListModel<Materia> modeloOptativas    = new DefaultListModel<>();
    private List<Carrera> carreras;

    public AltaCarreraPanel() {
        initComponents();
        wireUI();
    }
    
    public AltaCarreraPanel(List<Carrera> carreras) {
        this();                
        this.carreras = carreras; 
    }

    public void setMateriasDisponibles(List<Materia> materias) {
        modeloDisponibles.clear();
        for (Materia m : materias) {
            modeloDisponibles.addElement(m);
        }
    }
    
    private void wireUI() {
        AgregarObligatoriaButton.addActionListener(this::onAgregarObligatoria);
        eliminarObligatoria.addActionListener(this::onEliminarObligatoria);
        AgregarOptativa.addActionListener(this::onAgregarOptativa);
        EliminarOptativa.addActionListener(this::onEliminarOptativa);
        GuardarButton.addActionListener(this::onGuardar);
        comboTipoPlan.setModel(new DefaultComboBoxModel<>(
            Arrays.stream(PlanDeEstudio.TipoDePlan.values())
            .map(Enum::name)
            .toArray(String[]::new)));
        spinOptativas.setModel(new SpinnerNumberModel(0, 0, 99, 1));

    }

    private void onAgregarObligatoria(ActionEvent e) {
        mover(listDisponibles, modeloDisponibles, modeloObligatorias);
    }

    private void onEliminarObligatoria(ActionEvent e) {
        mover(listObligatorias, modeloObligatorias, modeloDisponibles);
    }

    private void onAgregarOptativa(ActionEvent e) {
        mover(listDisponibles, modeloDisponibles, modeloOptativas);
    }

    private void onEliminarOptativa(ActionEvent e) {
        mover(listOptativas, modeloOptativas, modeloDisponibles);
    }

    private void onGuardar(ActionEvent e) {
        String nombre = campoNombreCarrera.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresá el nombre de la carrera.", "Faltan datos",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String elegido = (String) comboTipoPlan.getSelectedItem();
        if (elegido == null) {
            JOptionPane.showMessageDialog(this, "Elegí un tipo de plan.", "Faltan datos",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        PlanDeEstudio.TipoDePlan tipo = PlanDeEstudio.TipoDePlan.valueOf(elegido);
        int cantOpt = (Integer) spinOptativas.getValue();

        PlanDeEstudio plan = new PlanDeEstudio(tipo, cantOpt);
        for (int i = 0; i < modeloObligatorias.size(); i++) {
            plan.agregarObligatoria(modeloObligatorias.get(i));
        }
        for (int i = 0; i < modeloOptativas.size(); i++) {
            plan.agregarOptativa(modeloOptativas.get(i));
        }

        Carrera carrera = new Carrera(nombre, plan);
        if (carreras != null){
            carreras.add(carrera);
        }

        JOptionPane.showMessageDialog(this,
            "Carrera creada:\n" + carrera + "\n" +
            "Obligatorias: " + modeloObligatorias.size() + " | Optativas: " + modeloOptativas.size()
        );

        campoNombreCarrera.setText("");
        comboTipoPlan.setSelectedIndex(0);
        spinOptativas.setValue(0);
        modeloObligatorias.clear();
        modeloOptativas.clear();
    }

    private void mover(JList<Materia> origen,
                       DefaultListModel<Materia> mOrigen,
                       DefaultListModel<Materia> mDestino) {
        for (Materia m : origen.getSelectedValuesList()) {
            if (!contiene(mDestino, m)) {
                mDestino.addElement(m);
            }
            quitar(mOrigen, m);
        }
    }

    private boolean contiene(DefaultListModel<Materia> m, Materia x) {
        for (int i = 0; i < m.getSize(); i++) {
            if (m.get(i).equals(x)) return true;
        }
        return false;
    }

    private void quitar(DefaultListModel<Materia> m, Materia x) {
        for (int i = 0; i < m.getSize(); i++) {
            if (m.get(i).equals(x)) { m.remove(i); return; }
        }
    }


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        campoNombreCarrera = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        comboTipoPlan = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        listObligatorias = new javax.swing.JList<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        listOptativas = new javax.swing.JList<>();
        jScrollPane3 = new javax.swing.JScrollPane();
        listDisponibles = new javax.swing.JList<>();
        AgregarObligatoriaButton = new javax.swing.JButton();
        eliminarObligatoria = new javax.swing.JButton();
        AgregarOptativa = new javax.swing.JButton();
        EliminarOptativa = new javax.swing.JButton();
        GuardarButton = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        spinOptativas = new javax.swing.JSpinner();

        jLabel1.setText("Alta de Carrera");

        jLabel2.setText("Nombre");

        campoNombreCarrera.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                campoNombreCarreraActionPerformed(evt);
            }
        });

        jLabel3.setText("Disponibles");

        jLabel4.setText("Plan de estudio");

        comboTipoPlan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel5.setText("Obligatorias");

        jLabel6.setText("Optativas");

        listObligatorias.setModel(modeloObligatorias);
        jScrollPane1.setViewportView(listObligatorias);

        listOptativas.setModel(modeloOptativas);
        jScrollPane2.setViewportView(listOptativas);

        listDisponibles.setModel(modeloDisponibles);
        jScrollPane3.setViewportView(listDisponibles);

        AgregarObligatoriaButton.setText("Agregar obligatoria");
        AgregarObligatoriaButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AgregarObligatoriaButtonActionPerformed(evt);
            }
        });

        eliminarObligatoria.setText("Eliminar obligatoria");
        eliminarObligatoria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                eliminarObligatoriaActionPerformed(evt);
            }
        });

        AgregarOptativa.setText("Agregar optativa");
        AgregarOptativa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AgregarOptativaActionPerformed(evt);
            }
        });

        EliminarOptativa.setText("Eliminar optativa");
        EliminarOptativa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EliminarOptativaActionPerformed(evt);
            }
        });

        GuardarButton.setText("Guardar");
        GuardarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GuardarButtonActionPerformed(evt);
            }
        });

        jLabel7.setText("Cantidad optativas");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel7)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addGap(153, 153, 153)
                            .addComponent(jLabel1))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(24, 24, 24)
                            .addComponent(jLabel2)
                            .addGap(50, 50, 50)
                            .addComponent(campoNombreCarrera, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel5)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(48, 48, 48)
                                .addComponent(jLabel6))
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(28, 28, 28)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(GuardarButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(eliminarObligatoria, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(AgregarOptativa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(EliminarOptativa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addGap(26, 26, 26)
                                        .addComponent(AgregarObligatoriaButton)
                                        .addGap(2, 2, 2)))))
                        .addContainerGap(28, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(comboTipoPlan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(133, 133, 133)
                        .addComponent(spinOptativas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(campoNombreCarrera, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(9, 9, 9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboTipoPlan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel7)
                    .addComponent(spinOptativas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6))
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(AgregarObligatoriaButton)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(eliminarObligatoria)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(AgregarOptativa)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(EliminarOptativa))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 7, Short.MAX_VALUE)))
                        .addGap(18, 18, 18)
                        .addComponent(GuardarButton)
                        .addGap(11, 11, 11))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void campoNombreCarreraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campoNombreCarreraActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_campoNombreCarreraActionPerformed

    private void AgregarObligatoriaButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AgregarObligatoriaButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AgregarObligatoriaButtonActionPerformed

    private void eliminarObligatoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarObligatoriaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_eliminarObligatoriaActionPerformed

    private void AgregarOptativaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AgregarOptativaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AgregarOptativaActionPerformed

    private void EliminarOptativaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EliminarOptativaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_EliminarOptativaActionPerformed

    private void GuardarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GuardarButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_GuardarButtonActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AgregarObligatoriaButton;
    private javax.swing.JButton AgregarOptativa;
    private javax.swing.JButton EliminarOptativa;
    private javax.swing.JButton GuardarButton;
    private javax.swing.JTextField campoNombreCarrera;
    private javax.swing.JComboBox<String> comboTipoPlan;
    private javax.swing.JButton eliminarObligatoria;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JList<modelos.Materia> listDisponibles;
    private javax.swing.JList<modelos.Materia> listObligatorias;
    private javax.swing.JList<modelos.Materia> listOptativas;
    private javax.swing.JSpinner spinOptativas;
    // End of variables declaration//GEN-END:variables
}
