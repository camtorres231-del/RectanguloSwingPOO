/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laura.rectangulo.modelo;

public class Rectangulo {

    private final Punto p1;
    private final Punto p2;

    public Rectangulo(Punto p1, Punto p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    // Calcular área
    public int calcularArea() {
        return Math.abs((p2.x - p1.x) * (p2.y - p1.y));
    }

    // Escalar (solo cambia p2)
    public void escalar(int nuevoX, int nuevoY) {
        p2.x = nuevoX;
        p2.y = nuevoY;
    }

    // Verificar si un punto está dentro
    public boolean contiene(Punto p) {
        return p.x >= p1.x && p.x <= p2.x &&
               p.y >= p1.y && p.y <= p2.y;
    }

    // Mover horizontal
    public void moverHorizontal(int dx) {
        p1.x += dx;
        p2.x += dx;
    }

    // Mover vertical
    public void moverVertical(int dy) {
        p1.y += dy;
        p2.y += dy;
    }
}