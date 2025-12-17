package entities;

public class main {

    public static void main(String[] args) {

        System.out.println("=== DEMOSTRACIÓN DE LA CLASE PERSONA ===\n");

        Persona p1 = new Persona();
        System.out.println("Objeto p1 creado con constructor por defecto:");
        System.out.println("Valores iniciales -> Nombre: " + p1.getNombre() +
                ", Apellidos: " + p1.getApellidos() +
                ", Edad: " + p1.getEdad());

        p1.setNombre("Sebastian");
        p1.setApellidos("Manrique");
        p1.setEdad(20);
        p1.setDni("12345678Z");
        p1.setEmail("sebastian@email.com");
        p1.setTelefono("600123456");
        p1.setAltura(1.75);
        p1.setCasado(false);

        System.out.println("\nDespués de usar setters:");
        System.out.println("p1 -> " + p1.getNombre() + " " + p1.getApellidos() +
                ", Edad: " + p1.getEdad() + ", Casado: " + p1.isCasado());

        Persona p2 = new Persona("Ana", "García López", "87654321Y", "ana@email.com",
                "600987654", 28, 1.65, true);

        System.out.println("\nObjeto p2 creado con constructor completo:");
        System.out.println("p2 -> " + p2.getNombre() + " " + p2.getApellidos() +
                ", DNI: " + p2.getDni() + ", Casado: " + p2.isCasado());

        System.out.println("Altura de p2: " + p2.getAltura() + " m");
        p2.setCasado(false);
        System.out.println("Después de setter -> ¿Casado p2? " + p2.isCasado());

        System.out.println("\n--- Pruebas de métodos estáticos ---");
        System.out.println("Saludo formal para p1: " + Persona.saludoFormal(p1.getNombre(), p1.getApellidos()));
        System.out.println("¿Es p1 mayor de edad? " + Persona.esMayorDeEdad(p1.getEdad()));
        System.out.println("¿Es p2 mayor de edad? " + Persona.esMayorDeEdad(p2.getEdad()));
        System.out.println("¿DNI de p1 válido? " + Persona.esDniValido(p1.getDni()));
        System.out.println("¿DNI de p2 válido? " + Persona.esDniValido(p2.getDni()));
        System.out.println("¿DNI inválido de ejemplo válido? " + Persona.esDniValido("1234567A"));

        System.out.println("\n=== FIN DE LA DEMOSTRACIÓN ===");
    }
}