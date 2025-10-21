/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package desafio5;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class actividad1 extends JFrame {

  private JTextField pantalla;
  private double num1 = 0, num2 = 0, resultado = 0;
  private String operador = "";
  private boolean nuevoCalculo = false;

  public actividad1() {
	setTitle("Calculadora Simple");
	setSize(300, 400);
	setDefaultCloseOperation(EXIT_ON_CLOSE);
	setLayout(new BorderLayout());
	setResizable(false);
	setLocationRelativeTo(null);

	// ==== PANTALLA ====
	pantalla = new JTextField();
	pantalla.setEditable(false);
	pantalla.setFont(new Font("Consolas", Font.BOLD, 28));
	pantalla.setHorizontalAlignment(JTextField.RIGHT);
	pantalla.setBackground(new Color(245, 245, 245));
	pantalla.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
	add(pantalla, BorderLayout.NORTH);

	// ==== PANEL DE BOTONES ====
	JPanel panelNumeros = new JPanel(new GridLayout(5, 4, 5, 5));
	panelNumeros.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
	panelNumeros.setBackground(new Color(220, 220, 220));

	String[] botones = {
	  "7", "8", "9", "/",
	  "4", "5", "6", "*",
	  "1", "2", "3", "-",
	  "0", "C", "=", "+"
	};

	for (String texto : botones) {
	  JButton boton = new JButton(texto);
	  boton.setFont(new Font("Arial", Font.BOLD, 20));
	  boton.setFocusPainted(false);

	  // Colores por tipo
	  if (texto.equals("C")) {
		boton.setBackground(new Color(230, 80, 80));
		boton.setForeground(Color.WHITE);
	  } else if (texto.equals("=")) {
		boton.setBackground(new Color(60, 160, 80));
		boton.setForeground(Color.WHITE);
	  } else if (texto.matches("[/*\\-+]")) {
		boton.setBackground(new Color(180, 180, 200));
		boton.setForeground(Color.BLACK);
	  } else {
		boton.setBackground(new Color(240, 240, 240));
		boton.setForeground(Color.BLACK);
	  }

	  boton.addActionListener(e -> botonPresionado(texto));
	  panelNumeros.add(boton);
	}

	add(panelNumeros, BorderLayout.CENTER);
  }

  private void botonPresionado(String texto) {
	if (texto.matches("[0-9]")) {
	  if (nuevoCalculo) {
		pantalla.setText("");
		nuevoCalculo = false;
	  }
	  pantalla.setText(pantalla.getText() + texto);
	} else if (texto.matches("[/*\\-+]")) {
	  try {
		num1 = Double.parseDouble(pantalla.getText());
		operador = texto;
		pantalla.setText(pantalla.getText() + " " + operador + " ");
		nuevoCalculo = false;
	  } catch (Exception e) {
		pantalla.setText("Error");
	  }
	} else if (texto.equals("=")) {
	  try {
		String textoPantalla = pantalla.getText().trim();

		// Buscar el operador dentro del texto
		int index = textoPantalla.indexOf(" " + operador + " ");
		if (index == -1) {
		  pantalla.setText("Error");
		  return;
		}

		// Separar los dos operandos usando substring
		String parte1 = textoPantalla.substring(0, index).trim();
		String parte2 = textoPantalla.substring(index + (" " + operador + " ").length()).trim();

		// Parsear números
		num1 = Double.parseDouble(parte1);
		num2 = Double.parseDouble(parte2);

		// Calcular resultado
		switch (operador) {
		  case "+":
			resultado = num1 + num2;
			break;
		  case "-":
			resultado = num1 - num2;
			break;
		  case "*":
			resultado = num1 * num2;
			break;
		  case "/":
			resultado = (num2 != 0) ? num1 / num2 : Double.NaN;
			break;
		}

		// Mostrar resultado y preparar para nuevo cálculo
		pantalla.setText(String.valueOf(resultado));
		num1 = resultado;
		nuevoCalculo = true;

	  } catch (Exception e) {
		pantalla.setText("Error");
	  }
	} else if (texto.equals("C")) {
	  pantalla.setText("");
	  num1 = num2 = resultado = 0;
	  operador = "";
	  nuevoCalculo = false;
	}
  }

  public static void main(String[] args) {
	SwingUtilities.invokeLater(() -> new actividad1().setVisible(true));
  }

  @SuppressWarnings("unchecked")
  // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
  private void initComponents() {

    setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
      layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
      .addGap(0, 471, Short.MAX_VALUE)
    );
    layout.setVerticalGroup(
      layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
      .addGap(0, 324, Short.MAX_VALUE)
    );

    pack();
  }// </editor-fold>//GEN-END:initComponents
}

  // Variables declaration - do not modify//GEN-BEGIN:variables
  // End of variables declaration//GEN-END:variables

