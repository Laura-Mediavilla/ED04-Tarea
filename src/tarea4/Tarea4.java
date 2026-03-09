/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea4;
/**
 * Clase principal del programa.
 * Contiene el método main para probar algunas funciones de la clase Utilidades.
 *
 * @author Laura Mediavilla
 * @version 1.0
 * @since 2026
 */
public class Tarea4 {

    public static void main(String[] args) {
        System.out.println("60mph son " + Utilidades.kmhAms(Utilidades.mphAKmh(60)) + " metros por segundo");
        System.out.println("Si el cateto A mide 3cm y el cateto B mide 4cm, entonces la hipotenusa mide "
                + Utilidades.hipotenusa(3, 4) + "cm");
    }

}
