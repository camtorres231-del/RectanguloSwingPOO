package com.laura.rectangulo.vista;

import javax.swing.*;
import java.awt.*;
import com.laura.rectangulo.controlador.ControladorRectangulo;

public class VistaRectangulo extends JFrame {

    private JTextField txtX1, txtY1, txtX2, txtY2;
    private JTextField txtUnidades, txtPuntoX, txtPuntoY;
    private JButton btnArea, btnMoverH, btnMoverV, btnContiene;
    private ControladorRectangulo controlador;

    public VistaRectangulo(ControladorRectangulo controlador) {
        this.controlador = controlador;
        
        setTitle("Rectángulo - Calculadora Geométrica");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2));

        // Coordenadas iniciales
        add(new JLabel("X1:"));
        txtX1 = new JTextField("0");
        add(txtX1);
        
        add(new JLabel("Y1:"));
        txtY1 = new JTextField("0");
        add(txtY1);
        
        add(new JLabel("X2:"));
        txtX2 = new JTextField("5");
        add(txtX2);
        
        add(new JLabel("Y2:"));
        txtY2 = new JTextField("4");
        add(txtY2);

        // Botón Área
        btnArea = new JButton("Calcular Área");
        btnArea.addActionListener(e -> {
            int area = controlador.obtenerArea();
            JOptionPane.showMessageDialog(this, "El área es: " + area);
        });
        add(btnArea);
        add(new JLabel(""));

        // Mover Horizontal
        add(new JLabel("Unidades horizontales (+ derecha, - izquierda):"));
        txtUnidades = new JTextField("2");
        add(txtUnidades);
        
        btnMoverH = new JButton("Mover Horizontal");
        btnMoverH.addActionListener(e -> {
            int dx = Integer.parseInt(txtUnidades.getText());
            controlador.moverX(dx);
            JOptionPane.showMessageDialog(this, "Rectángulo movido horizontalmente " + dx + " unidades.");
        });
        add(btnMoverH);
        add(new JLabel(""));

        // Mover Vertical
        add(new JLabel("Unidades verticales (+ arriba, - abajo):"));
        JTextField txtUnidadesV = new JTextField("2");
        add(txtUnidadesV);
        
        btnMoverV = new JButton("Mover Vertical");
        btnMoverV.addActionListener(e -> {
            int dy = Integer.parseInt(txtUnidadesV.getText());
            controlador.moverY(dy);
            JOptionPane.showMessageDialog(this, "Rectángulo movido verticalmente " + dy + " unidades.");
        });
        add(btnMoverV);
        add(new JLabel(""));

        // Verificar Punto
        add(new JLabel("Punto X:"));
        txtPuntoX = new JTextField("2");
        add(txtPuntoX);
        
        add(new JLabel("Punto Y:"));
        txtPuntoY = new JTextField("2");
        add(txtPuntoY);
        
        btnContiene = new JButton("¿Contiene Punto?");
        btnContiene.addActionListener(e -> {
            int px = Integer.parseInt(txtPuntoX.getText());
            int py = Integer.parseInt(txtPuntoY.getText());
            boolean contiene = controlador.verificarPunto(px, py);
            JOptionPane.showMessageDialog(this, contiene ? "SÍ contiene el punto" : "NO contiene el punto");
        });
        add(btnContiene);
        add(new JLabel(""));

        setVisible(true);
    }
}