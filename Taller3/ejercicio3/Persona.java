package ejercicio3;

public class Persona {
    private static String nombre;

    public static void cambiarNombre(String nuevoNombre) {
        nombre = nuevoNombre; 
    }

    public static void mostrarNombre() {
        System.out.println("Nombre: " + nombre);
    }
}

