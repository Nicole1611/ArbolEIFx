/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arbolbinarioeifx.model;

public class Nodo<L> {
    public L valor;
    public Nodo<L> izquierdo;
    public Nodo<L> derecho;

    public Nodo(L valor) {
        this.valor = valor;
    }
}

