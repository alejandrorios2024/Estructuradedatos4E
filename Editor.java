package org.example;

import java.util.Stack;

class Accions {
    int id;
    String accion;

    Accions(int id, String accion) {
        this.id = id;
        this.accion = accion;
    }

    public String toString() {
        return id + ": " + accion;
    }
}

public class Editor {
    public static void main(String[] args) {
        Stack<Accions> pila = new Stack<>();

        Accions a1 = new Accions(1, "escribir titulo");
        Accions a2 = new Accions(2, "escribir parrafo");
        Accions a3 = new Accions(3, "borrar parrafo");

        pila.push(a1);
        pila.push(a2);
        pila.push(a3);

        System.out.println("se deshizo: " + pila.pop());
        System.out.println("la siguiente seria: " + pila.peek());

        System.out.println("acciones en la pila:");
        for (Accions a : pila) {
            System.out.println(a);
        }
    }
}
