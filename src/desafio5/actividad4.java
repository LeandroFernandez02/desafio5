/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package desafio5;

import javax.swing.*;

public class actividad4 extends javax.swing.JFrame {

  public actividad4() {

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
	while (true) {
	  String input = JOptionPane.showInputDialog(null, "Ingrese su edad:", "Validación de Edad", JOptionPane.QUESTION_MESSAGE);

	  if (input == null) { // Si presiona Cancelar
		JOptionPane.showMessageDialog(null, "Operación cancelada.", "Información", JOptionPane.INFORMATION_MESSAGE);
		break;
	  }

	  try {
		int edad = Integer.parseInt(input);

		if (edad < 18) {
		  JOptionPane.showMessageDialog(null, "Error: Debe ser mayor de 18 años.", "Error", JOptionPane.ERROR_MESSAGE);
		} else {
		  JOptionPane.showMessageDialog(null, "Bienvenido!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
		  break; // Salir del bucle
		}
	  } catch (NumberFormatException e) {
		JOptionPane.showMessageDialog(null, "Error: Debe ingresar un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
	  }
	}
  }

  // Variables declaration - do not modify//GEN-BEGIN:variables
  // End of variables declaration//GEN-END:variables
}
