package es.endes;

import entities.Persona;

public class Main {
    public static void main(String[] args) {
        // Constructor por defecto + setters
        Persona p1 = new Persona();
        System.out.println("1. Por defecto: " + p1.getNombre() + " " + p1.getApellidos());
        p1.setNombre("Sofía");
        p1.setApellidos("Rodríguez");
        p1.setEdad(16);
        System.out.println("Después de setters: " + p1.getNombre() + " " + p1.getApellidos() + ", edad: " + p1.getEdad());

        // Constructor completo
        Persona p2 = new Persona("Diego", "Fernández", "12345678Z", "diego@email.com",
                "666777888", 25, 1.80, true);
        System.out.println("\n2. Constructor completo:");
        System.out.println("Nombre: " + p2.getNombre() + " " + p2.getApellidos());
        System.out.println("Email: " + p2.getEmail());

        // Métodos estáticos
        System.out.println("\nMétodos estáticos:");
        System.out.println("¿Sofía es mayor de edad? " + Persona.esMayorDeEdad(p1.getEdad()));
        System.out.println("¿Diego es mayor de edad? " + Persona.esMayorDeEdad(p2.getEdad()));
        System.out.println(Persona.saludoFormal(p2.getNombre(), p2.getApellidos()));
    }
}