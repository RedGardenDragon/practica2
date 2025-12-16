package entities;

public class Persona {
    // 8 atributos privados (encapsulación)
    private String nombre;
    private String apellidos;
    private String dni;
    private String email;
    private String telefono;
    private int edad;
    private double altura;
    private boolean casado;

    // Constructor por defecto (público)
    public Persona() {
        this.nombre = "Desconocido";
        this.apellidos = "Sin apellidos";
        this.dni = "00000000A";
        this.email = "sin@email.com";
        this.telefono = "000000000";
        this.edad = 0;
        this.altura = 0.0;
        this.casado = false;
    }

    // Constructor completo (público)
    public Persona(String nombre, String apellidos, String dni, String email,
                   String telefono, int edad, double altura, boolean casado) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.email = email;
        this.telefono = telefono;
        this.edad = edad;
        this.altura = altura;
        this.casado = casado;
    }

    // Todos los getters y setters públicos
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    public boolean isCasado() { return casado; }
    public void setCasado(boolean casado) { this.casado = casado; }

    // Al menos 2 métodos estáticos públicos con sentido
    public static boolean esMayorDeEdad(int edad) {
        return edad >= 18;
    }

    public static String saludoFormal(String nombre, String apellidos) {
        return "Estimado/a " + nombre + " " + apellidos + ",";
    }
}