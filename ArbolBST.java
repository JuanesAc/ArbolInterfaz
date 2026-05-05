package org.example;
import java.util.*;

public class ArbolBST {

    private Nodo raiz;

    public ArbolBST() { raiz = null; }

    public boolean estaVacio() { return raiz == null; }

    public void agregar(int dato) { raiz = _agregar(raiz, dato); }
    private Nodo _agregar(Nodo n, int d) {
        if (n == null) return new Nodo(d);
        if (d < n.dato)      n.izq = _agregar(n.izq, d);
        else if (d > n.dato) n.der = _agregar(n.der, d);
        return n;
    }

    public boolean existeDato(int dato) { return _existe(raiz, dato); }
    private boolean _existe(Nodo n, int d) {
        if (n == null) return false;
        if (d == n.dato) return true;
        return d < n.dato ? _existe(n.izq, d) : _existe(n.der, d);
    }

    public int obtenerPeso() { return _peso(raiz); }
    private int _peso(Nodo n) { return n == null ? 0 : 1 + _peso(n.izq) + _peso(n.der); }

    public int obtenerAltura() { return _altura(raiz); }
    private int _altura(Nodo n) {
        return n == null ? 0 : 1 + Math.max(_altura(n.izq), _altura(n.der));
    }

    public int obtenerNivel(int dato) { return _nivel(raiz, dato, 1); }
    private int _nivel(Nodo n, int d, int lv) {
        if (n == null) return -1;
        if (d == n.dato) return lv;
        return d < n.dato ? _nivel(n.izq, d, lv + 1) : _nivel(n.der, d, lv + 1);
    }

    public int contarHojas() { return _hojas(raiz); }
    private int _hojas(Nodo n) {
        if (n == null) return 0;
        if (n.izq == null && n.der == null) return 1;
        return _hojas(n.izq) + _hojas(n.der);
    }

    public int obtenerMenor() {
        if (estaVacio()) throw new RuntimeException("Árbol vacío");
        Nodo c = raiz; while (c.izq != null) c = c.izq; return c.dato;
    }
    public int obtenerNodoMenor() { return obtenerMenor(); }

    public int obtenerNodoMayor() {
        if (estaVacio()) throw new RuntimeException("Árbol vacío");
        Nodo c = raiz; while (c.der != null) c = c.der; return c.dato;
    }

    public List<Integer> imprimirAmplitud() {
        List<Integer> res = new ArrayList<>();
        if (estaVacio()) return res;
        Queue<Nodo> q = new LinkedList<>();
        q.add(raiz);
        while (!q.isEmpty()) {
            Nodo n = q.poll(); res.add(n.dato);
            if (n.izq != null) q.add(n.izq);
            if (n.der != null) q.add(n.der);
        }
        return res;
    }

    public List<Integer> inorden() {
        List<Integer> r = new ArrayList<>(); _inorden(raiz, r); return r;
    }
    private void _inorden(Nodo n, List<Integer> r) {
        if (n == null) return;
        _inorden(n.izq, r); r.add(n.dato); _inorden(n.der, r);
    }

    public List<Integer> preorden() {
        List<Integer> r = new ArrayList<>(); _preorden(raiz, r); return r;
    }
    private void _preorden(Nodo n, List<Integer> r) {
        if (n == null) return;
        r.add(n.dato); _preorden(n.izq, r); _preorden(n.der, r);
    }

    public List<Integer> postorden() {
        List<Integer> r = new ArrayList<>(); _postorden(raiz, r); return r;
    }
    private void _postorden(Nodo n, List<Integer> r) {
        if (n == null) return;
        _postorden(n.izq, r); _postorden(n.der, r); r.add(n.dato);
    }

    public void eliminar(int dato) { raiz = _eliminar(raiz, dato); }
    private Nodo _eliminar(Nodo n, int d) {
        if (n == null) return null;
        if (d < n.dato)      n.izq = _eliminar(n.izq, d);
        else if (d > n.dato) n.der = _eliminar(n.der, d);
        else {
            if (n.izq == null) return n.der;
            if (n.der == null) return n.izq;
            Nodo s = n.der; while (s.izq != null) s = s.izq;
            n.dato = s.dato; n.der = _eliminar(n.der, s.dato);
        }
        return n;
    }

    public void borrarArbol() { raiz = null; }
    public Nodo getRaiz()     { return raiz; }
}
