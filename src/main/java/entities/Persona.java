package entities;

/**
 * Clase que representa a una persona con datos personales básicos.
 * Incluye información de identificación, contacto y estado personal,
 * así como métodos de acceso y utilidades relacionadas.
 *
 * @author Ulises
 * @version 1.0
 */
public class Persona {

    /** Nombre de la persona */
    private String nombre;

    /** Apellidos de la persona */
    private String apellidos;

    /** Documento Nacional de Identidad (DNI) */
    private String dni;

    /** Correo electrónico de la persona */
    private String email;

    /** Número de teléfono de la persona */
    private String telefono;

    /** Edad de la persona */
    private int edad;

    /** Altura de la persona en metros */
    private double altura;

    /** Indica si la persona está casada */
    private boolean casado;

    /**
     * Constructor por defecto.
     * Inicializa la persona con valores genéricos.
     */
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

    /**
     * Constructor con todos los atributos.
     *
     * @param nombre Nombre de la persona
     * @param apellidos Apellidos de la persona
     * @param dni DNI de la persona
     * @param email Correo electrónico
     * @param telefono Teléfono de contacto
     * @param edad Edad de la persona
     * @param altura Altura en metros
     * @param casado Estado civil
     */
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

    /**
     * Devuelve el nombre de la persona.
     *
     * @return nombre de la persona
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Modifica el nombre de la persona.
     *
     * @param nombre Nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve los apellidos de la persona.
     *
     * @return apellidos
     */
    public String getApellidos() {
        return apellidos;
    }

    /**
     * Modifica los apellidos de la persona.
     *
     * @param apellidos Nuevos apellidos
     */
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    /**
     * Devuelve el DNI de la persona.
     *
     * @return DNI
     */
    public String getDni() {
        return dni;
    }

    /**
     * Modifica el DNI de la persona.
     *
     * @param dni Nuevo DNI
     */
    public void setDni(String dni) {
        this.dni = dni;
    }

    /**
     * Devuelve el correo electrónico.
     *
     * @return email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Modifica el correo electrónico.
     *
     * @param email Nuevo correo electrónico
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Devuelve el teléfono de contacto.
     *
     * @return teléfono
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Modifica el teléfono de contacto.
     *
     * @param telefono Nuevo teléfono
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Devuelve la edad de la persona.
     *
     * @return edad
     */
    public int getEdad() {
        return edad;
    }

    /**
     * Modifica la edad de la persona.
     *
     * @param edad Nueva edad
     */
    public void setEdad(int edad) {
        this.edad = edad;
    }

    /**
     * Devuelve la altura de la persona.
     *
     * @return altura en metros
     */
    public double getAltura() {
        return altura;
    }

    /**
     * Modifica la altura de la persona.
     *
     * @param altura Nueva altura en metros
     */
    public void setAltura(double altura) {
        this.altura = altura;
    }

    /**
     * Indica si la persona está casada.
     *
     * @return true si está casada, false en caso contrario
     */
    public boolean isCasado() {
        return casado;
    }

    /**
     * Modifica el estado civil.
     *
     * @param casado Nuevo estado civil
     */
    public void setCasado(boolean casado) {
        this.casado = casado;
    }

    /**
     * Comprueba si una edad corresponde a una persona mayor de edad.
     *
     * @param edad Edad a comprobar
     * @return true si es mayor o igual a 18, false en caso contrario
     */
    public static boolean esMayorDeEdad(int edad) {
        return edad >= 18;
    }

    /**
     * Comprueba si un DNI tiene un formato válido.
     *
     * @param dni DNI a validar
     * @return true si el formato es correcto, false en caso contrario
     */
    public static boolean esDniValido(String dni) {
        if (dni == null || dni.length() != 9) {
            return false;
        }
        for (int i = 0; i < 8; i++) {
            if (!Character.isDigit(dni.charAt(i))) {
                return false;
            }
        }
        return Character.isLetter(dni.charAt(8));
    }

    /**
     * Genera un saludo formal a partir del nombre y los apellidos.
     *
     * @param nombre Nombre de la persona
     * @param apellidos Apellidos de la persona
     * @return saludo formal
     */
    public static String saludoFormal(String nombre, String apellidos) {
        return "Estimado/a " + nombre + " " + apellidos + ",";
    }
}
