/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package desafio5;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class actividad2 extends javax.swing.JFrame {

  private JLabel etiqueta;
  private JComboBox<Integer> comboTamanio;

  public actividad2() {
	setTitle("Cambio de Tamaño de Fuente");
	setSize(400, 200);
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	setLayout(new FlowLayout());

	// JLabel inicial
	etiqueta = new JLabel("Texto de ejemplo");
	etiqueta.setFont(new Font("Arial", Font.PLAIN, 12));
	add(etiqueta);

	// JComboBox con los tamaños
	Integer[] tamanios = {12, 14, 16, 18, 20};
	comboTamanio = new JComboBox<>(tamanios);
	comboTamanio.setSelectedItem(12); // Tamaño inicial
	add(comboTamanio);

	// Listener para cambiar el tamaño de fuente
	comboTamanio.addActionListener(new ActionListener() {
	  @Override
	  public void actionPerformed(ActionEvent e) {
		int tamanioSeleccionado = (int) comboTamanio.getSelectedItem();
		etiqueta.setFont(new Font("Arial", Font.PLAIN, tamanioSeleccionado));
	  }
	});

	setVisible(true);
  }

  @SuppressWarnings("unchecked")
  // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
  private void initComponents() {

    setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
      layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
      .addGap(0, 400, Short.MAX_VALUE)
    );
    layout.setVerticalGroup(
      layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
      .addGap(0, 300, Short.MAX_VALUE)
    );

    pack();
  }// </editor-fold>//GEN-END:initComponents

  public static void main(String args[]) {
	java.awt.EventQueue.invokeLater(() -> new actividad2().setVisible(true));
  }

  // Variables declaration - do not modify//GEN-BEGIN:variables
  // End of variables declaration//GEN-END:variables
}
