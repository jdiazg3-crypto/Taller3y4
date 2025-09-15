package Ejercicio1;

public class Main {
     public static void main(String[] args) {

        Estudiante estudiante1 = new Estudiante();

        estudiante1.setNombre("Laura");
        estudiante1.setEdad(20);
        estudiante1.setNotaPromedio(4.3);

        System.out.println("Nombre: " + estudiante1.getNombre());
        System.out.println("Edad: " + estudiante1.getEdad());
        System.out.println("Nota Promedio: " + estudiante1.getNotaPromedio());

        estudiante1.setEdad(-5);       
        estudiante1.setNotaPromedio(7.0);   
    }
}
