/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laura.rectangulo.controlador;

import com.laura.rectangulo.modelo.Rectangulo;
import com.laura.rectangulo.modelo.Punto;

public class ControladorRectangulo {

    private final Rectangulo rectangulo;

    public ControladorRectangulo(Rectangulo rectangulo) {
        this.rectangulo = rectangulo;
    }

    public int obtenerArea() {
        return rectangulo.calcularArea();
    }

    public boolean verificarPunto(int x, int y) {
        return rectangulo.contiene(new Punto(x, y));
    }

    public void moverX(int dx) {
        rectangulo.moverHorizontal(dx);
    }

    public void moverY(int dy) {
        rectangulo.moverVertical(dy);
    }

    public void escalar(int x, int y) {
        rectangulo.escalar(x, y);
    }
}