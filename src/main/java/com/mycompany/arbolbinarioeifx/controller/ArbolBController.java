package com.mycompany.arbolbinarioeifx.controller;

import com.mycompany.arbolbinarioeifx.model.ArbolBinario;
import com.mycompany.arbolbinarioeifx.view.ArbolBCanva;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;

public class ArbolBController {

    @FXML private TextField txtNumero;
    @FXML private StackPane canvasHolder;
    @FXML private Label lblEstado;

    private ArbolBCanva canvas;
    private final ArbolBinario<Integer> arbol = new ArbolBinario<>();

    @FXML
    private void initialize() {
        canvas = new ArbolBCanva();
        canvasHolder.getChildren().add(canvas);
        refreshView();
    }

    // ================= INSERTAR =================
    @FXML
    private void insertar() {
        try {
            int numero = Integer.parseInt(txtNumero.getText());
            arbol.insertar(numero);
            lblEstado.setText("Número insertado correctamente");
            txtNumero.clear();
            refreshView();
        } catch (NumberFormatException e) {
            lblEstado.setText("Ingrese un número válido");
        }
    }

    // ================= RECORRIDOS =================
    @FXML
    private void mostrarInorden() {
        lblEstado.setText("Inorden: " + arbol.inordenLista());
    }

    @FXML
    private void mostrarPreorden() {
        lblEstado.setText("Preorden: " + arbol.preordenLista());
    }

    @FXML
    private void mostrarPostorden() {
        lblEstado.setText("Postorden: " + arbol.postordenLista());
    }

    // ================= BUSCAR =================
    @FXML
    private void buscar() {
        try {
            int numero = Integer.parseInt(txtNumero.getText());
            boolean encontrado = arbol.buscar(numero);

            if (encontrado) {
                lblEstado.setText("Número encontrado");
            } else {
                lblEstado.setText("Número NO encontrado");
            }
        } catch (NumberFormatException e) {
            lblEstado.setText("Ingrese un número válido para buscar");
        }
    }

    // ================= UTILIDADES =================
    @FXML
    private void contarNodos() {
        lblEstado.setText("Cantidad de nodos: " + arbol.contarNodos());
    }

    @FXML
    private void mostrarAltura() {
        lblEstado.setText("Altura del árbol: " + arbol.altura());
    }

    // ================= REFRESH =================
    private void refreshView() {
        canvas.setArbol(arbol);
        canvas.render();
    }
}

