package Ejercicio2;

public class Main {
    public static void main(String[] args) {
        Coche coche1 = new Coche("Toyota", "Corolla", 180);

        System.out.println("Marca: " + coche1.getMarca());
        System.out.println("Velocidad máxima actual: " + coche1.getVelocidadMaxima());

        coche1.acelerar(20);   
        coche1.acelerar(-10);  
    }
}
