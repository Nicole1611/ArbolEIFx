package com.mycompany.arbolbinarioeifx.view;

import com.mycompany.arbolbinarioeifx.model.ArbolBinario;
import com.mycompany.arbolbinarioeifx.model.Nodo;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

/**
 * Canvas para dibujar un Árbol Binario de Búsqueda (ABB)
 * con nodos cuadrados
 */
public class ArbolBCanva extends Canvas {

    private ArbolBinario<?> arbol;
    private TipoRecorrido tipoRecorrido = TipoRecorrido.INORDEN;

    // Tamaño del nodo
    private static final double NODE_SIZE = 50;

    public ArbolBCanva() {
        setWidth(900);
        setHeight(500);
    }

    public void setArbol(ArbolBinario<?> arbol) {
        this.arbol = arbol;
    }

    public void setTipoRecorrido(TipoRecorrido tipoRecorrido) {
        this.tipoRecorrido = tipoRecorrido;
    }

    // ================= RENDER =================
    public void render() {
        GraphicsContext g = getGraphicsContext2D();
        g.setFill(Color.WHITE);
        g.fillRect(0, 0, getWidth(), getHeight());

        if (arbol == null || arbol.estaVacio()) {
            g.setFill(Color.GRAY);
            g.setFont(Font.font(16));
            g.fillText("Árbol vacío", 40, 40);
            return;
        }

        if (tipoRecorrido == TipoRecorrido.INSERCION) {
            dibujarOrdenInsercion(g);
        } else {
            dibujarArbol(g, arbol.getRaiz(), getWidth() / 2, 60, getWidth() / 4);
        }
    }

    // ================= DIBUJO DEL ÁRBOL =================
    private void dibujarArbol(GraphicsContext g, Nodo<?> n,
                              double x, double y, double offset) {
        if (n == null) return;

        double childY = y + 90;

        // Línea izquierda
        if (n.izquierdo != null) {
            g.strokeLine(x, y + NODE_SIZE / 2,
                         x - offset, childY - NODE_SIZE / 2);
            dibujarArbol(g, n.izquierdo,
                          x - offset, childY, offset / 2);
        }

        // Línea derecha
        if (n.derecho != null) {
            g.strokeLine(x, y + NODE_SIZE / 2,
                         x + offset, childY - NODE_SIZE / 2);
            dibujarArbol(g, n.derecho,
                          x + offset, childY, offset / 2);
        }

        // ===== NODO CUADRADO =====
        double half = NODE_SIZE / 2;

        g.setFill(Color.LIGHTBLUE);
        g.fillRect(x - half, y - half, NODE_SIZE, NODE_SIZE);

        g.setStroke(Color.BLACK);
        g.strokeRect(x - half, y - half, NODE_SIZE, NODE_SIZE);

        // Texto centrado
        g.setFill(Color.BLACK);
        g.setFont(Font.font(12));

        String texto = n.valor.toString();
        g.fillText(texto,
                   x - (texto.length() * 3),
                   y + 4);
    }

    // ================= ORDEN DE INSERCIÓN =================
    private void dibujarOrdenInsercion(GraphicsContext g) {
        g.setFill(Color.BLACK);
        g.setFont(Font.font(14));

        double x = 40;
        double y = 50;

        g.fillText("Orden de inserción:", x, y);
        y += 30;

        for (Object valor : arbol.getOrdenInsercion()) {
            g.fillText(valor.toString(), x, y);
            y += 25;
        }
    }
}
