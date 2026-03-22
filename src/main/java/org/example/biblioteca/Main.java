package org.example.biblioteca;

public class Main {

    public static void main(String[] args) {

        MaterialBiblioteca[] materiales = new MaterialBiblioteca[3];

        materiales[0] = new Libro("Aprendiendo Java", "Carlos Ruiz", 2020, "Programacion");
        materiales[1] = new Revista("Tecnologia Actual", "Editorial Tech", 2023, 15);
        materiales[2] = new Tesis("Uso de aplicaciones moviles en estudiantes", "Laura Gomez", 2022, "Universidad del Valle");

        for (MaterialBiblioteca material : materiales) {
            material.mostrarInfo();
        }
    }
}