/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package desafio5;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class actividad3 extends javax.swing.JFrame {

  private JList<String> listaLenguajes;
  private DefaultListModel<String> modelo;

  public actividad3() {
	setTitle("Selector de Lenguajes");
	setSize(400, 300);
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	setLocationRelativeTo(null); // Centrar ventana
	setLayout(new BorderLayout());

	// Crear modelo y agregar elementos
	modelo = new DefaultListModel<>();
	modelo.addElement("Java");
	modelo.addElement("Python");
	modelo.addElement("C++");
	modelo.addElement("JavaScript");
	modelo.addElement("C#");
	modelo.addElement("Ruby");

	// Crear JList
	listaLenguajes = new JList<>(modelo);
	listaLenguajes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // Selección simple
	JScrollPane scrollPane = new JScrollPane(listaLenguajes);
	add(scrollPane, BorderLayout.CENTER);

	// Listener para doble clic
	listaLenguajes.addMouseListener(new MouseAdapter() {
	  public void mouseClicked(MouseEvent e) {
		if (e.getClickCount() == 2) { // Doble clic
		  int index = listaLenguajes.locationToIndex(e.getPoint());
		  if (index >= 0) {
			String lenguaje = modelo.getElementAt(index);
			mostrarInfoLenguaje(lenguaje);
		  }
		}
	  }
	});
  }

  private void mostrarInfoLenguaje(String lenguaje) {
	String info = switch (lenguaje) {
	  case "Java" ->
		"Java: Lenguaje orientado a objetos, multiplataforma, usado en apps empresariales y Android.";
	  case "Python" ->
		"Python: Lenguaje interpretado, fácil de aprender, muy usado en ciencia de datos y web.";
	  case "C++" ->
		"C++: Lenguaje de alto rendimiento, usado en desarrollo de sistemas y videojuegos.";
	  case "JavaScript" ->
		"JavaScript: Lenguaje para desarrollo web, interactúa con HTML y CSS.";
	  case "C#" ->
		"C#: Lenguaje de Microsoft, usado en aplicaciones Windows y juegos con Unity.";
	  case "Ruby" ->
		"Ruby: Lenguaje dinámico, conocido por su framework web Ruby on Rails.";
	  default ->
		"Información no disponible.";
	};

	JOptionPane.showMessageDialog(this, info, "Información de " + lenguaje, JOptionPane.INFORMATION_MESSAGE);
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
	java.awt.EventQueue.invokeLater(() -> new actividad3().setVisible(true));
  }

  // Variables declaration - do not modify//GEN-BEGIN:variables
  // End of variables declaration//GEN-END:variables
}
