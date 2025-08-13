package com.example;

public class Main {
    public static void main(String[] args) {

// TODO: Crear método main para:
        // 1. Crear dos objetos Estudiante con diferentes valores
        Estudiante estudiante1 = new Estudiante("Mariana", 18, 6.5);
        Estudiante estudiante2 = new Estudiante("Lina", 22, 9.0);

        // 2. Mostrar la información de ambos estudiantes
        estudiante1.mostrarInformacion();
        estudiante2.mostrarInformacion();

        // 3. Modificar algún atributo usando un setter
        estudiante1.setEdad(21);
        estudiante2.setPromedio(9.5);

        // 4. Mostrar la información actualizada
        System.out.println("Información actualizada:");
        estudiante1.mostrarInformacion();
        estudiante2.mostrarInformacion();



// TODO: Crear método main para:
        // 1. Crear un libro usando el constructor completo
        Libro libro1 = new Libro("La casa de los espiritus", "Isabel Allende", 50.000);

        // 2. Crear un libro usando el constructor con solo titulo y autor
        Libro libro2 = new Libro("Crónica de una muerte anunciada", "Gabriel García Márquez");

        // 3. Mostrar información de ambos libros
        libro1.mostrarInformacion();
        libro2.mostrarInformacion();

        // 4. Aplicar descuento usando ambas versiones del método
        libro1.aplicarDescuento(10); // 10% de descuento
        libro2.aplicarDescuento(5); // 5% de descuento

        // 5. Mostrar información actualizada de los libros
        System.out.println("Información actualizada de los libros:");
        libro1.mostrarInformacion();
        libro2.mostrarInformacion();
    }
}