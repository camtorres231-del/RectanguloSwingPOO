/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laura.proyecto2rectangulo;

import com.laura.rectangulo.modelo.Punto;
import com.laura.rectangulo.modelo.Rectangulo;
import com.laura.rectangulo.controlador.ControladorRectangulo;
import com.laura.rectangulo.vista.VistaRectangulo;

public class AppRectangulo {

    public static void main(String[] args) {

        Punto p1 = new Punto(0, 0);
        Punto p2 = new Punto(5, 4);

        Rectangulo rect = new Rectangulo(p1, p2);

        ControladorRectangulo controlador = new ControladorRectangulo(rect);

        new VistaRectangulo(controlador);
    }
}