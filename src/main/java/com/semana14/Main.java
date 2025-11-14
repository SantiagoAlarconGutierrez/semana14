package com.semana14;

public class Main {
    public static void main(String[] args) {
        ListaSimplementeOrdenada lista = new ListaSimplementeOrdenada();
        lista.insertar(5);
        lista.insertar(2);
        lista.insertar(8);
        lista.insertar(1);
        lista.insertar(9);

        System.out.println("Lista ordenada:");
        lista.mostrar();
    }
} 