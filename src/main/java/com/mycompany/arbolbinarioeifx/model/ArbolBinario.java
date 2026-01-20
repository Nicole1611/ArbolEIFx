package com.mycompany.arbolbinarioeifx.model;

import java.util.ArrayList;
import java.util.List;

public class ArbolBinario<L extends Comparable<L>> {

    private Nodo<L> raiz;
    private List<L> ordenInsercion;

    public ArbolBinario() {
        this.raiz = null;
        this.ordenInsercion = new ArrayList<>();
    }

    public void insertar(L valor) {
        ordenInsercion.add(valor);
        raiz = insertarRec(raiz, valor);
    }

    private Nodo<L> insertarRec(Nodo<L> actual, L valor) {
        if (actual == null) return new Nodo<>(valor);

        int cmp = valor.compareTo(actual.valor);

        if (cmp < 0) {
            actual.izquierdo = insertarRec(actual.izquierdo, valor);
        } else if (cmp > 0) {
            actual.derecho = insertarRec(actual.derecho, valor);
        }
        return actual;
    }

    public Nodo<L> getRaiz() {
        return raiz;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    public List<L> getOrdenInsercion() {
        return new ArrayList<>(ordenInsercion);
    }

    public List<L> inordenLista() {
    List<L> r = new ArrayList<>();
    inordenListaRec(raiz, r);
    return r;
}

private void inordenListaRec(Nodo<L> n, List<L> r) {
    if (n == null) return;
    inordenListaRec(n.izquierdo, r);
    r.add(n.valor);
    inordenListaRec(n.derecho, r);
}

public List<L> preordenLista() {
    List<L> r = new ArrayList<>();
    preordenListaRec(raiz, r);
    return r;
}

private void preordenListaRec(Nodo<L> n, List<L> r) {
    if (n == null) return;
    r.add(n.valor);
    preordenListaRec(n.izquierdo, r);
    preordenListaRec(n.derecho, r);
}

public List<L> postordenLista() {
    List<L> r = new ArrayList<>();
    postordenListaRec(raiz, r);
    return r;
}

private void postordenListaRec(Nodo<L> n, List<L> r) {
    if (n == null) return;
    postordenListaRec(n.izquierdo, r);
    postordenListaRec(n.derecho, r);
    r.add(n.valor);
}


    public boolean buscar(L valor) {
        return buscarRec(raiz, valor);
    }

    private boolean buscarRec(Nodo<L> n, L valor) {
        if (n == null) return false;
        int cmp = valor.compareTo(n.valor);
        if (cmp == 0) return true;
        if (cmp < 0) return buscarRec(n.izquierdo, valor);
        return buscarRec(n.derecho, valor);
    }

    public int contarNodos() {
        return contarNodosRec(raiz);
    }

    private int contarNodosRec(Nodo<L> n) {
        if (n == null) return 0;
        return 1 + contarNodosRec(n.izquierdo)
                 + contarNodosRec(n.derecho);
    }

    public int altura() {
        return alturaRec(raiz);
    }

    private int alturaRec(Nodo<L> n) {
        if (n == null) return 0;
        return 1 + Math.max(
                alturaRec(n.izquierdo),
                alturaRec(n.derecho)
        );
    }
}
