package com.mycompany.ayed.practica3;

public class ColaPrioridad {
    private int max;
    private Auto[] cola;
    private int tamaño;

    public ColaPrioridad() {
        this.max=200;
        this.cola=new Auto[max];
        this.tamaño=0;
    }

    public void insertar(Auto auto) {
        if (tamaño == max) {
            System.out.println("Cola llena (desbordamiento).");
            return;
        }

        int i = tamaño - 1;
        while (i >= 0 && !cola[i].getPreferente() && auto.getPreferente()) {
            cola[i + 1] = cola[i];
            i--;
        }

        cola[i + 1] = auto;
        tamaño++;
        System.out.println("Auto insertado con prioridad: " + (auto.getPreferente() ? "Preferente" : "Normal"));
    }

    public Auto eliminar() {
        if (tamaño == 0) {
            System.out.println("Cola vacía.");
            return null;
        }

        Auto auto = cola[0];
        for (int i = 1; i < tamaño; i++) {
            cola[i - 1] = cola[i];
        }
        tamaño--;
        return auto;
    }

    public boolean estaVacia() {
        return tamaño == 0;
    }

    public int getTamaño() {
        return tamaño;
    }
}
