/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tarea4;

public class Utilidades {

/**
 * Comprueba si un año es bisiesto.
 * 
 * @param anio año que se quiere comprobar
 * @return true si el año es bisiesto, false en caso contrario
 */
    public static boolean esBisiesto(int anio) {
        return (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0);
    }

/**
 * Convierte una velocidad de kilómetros por hora a metros por segundo.
 * 
 * @param kmh velocidad en kilómetros por hora
 * @return velocidad convertida a metros por segundo
 */
    
    public static double kmhAms(double kmh) {
        return kmh / 3.6;
    }

/**
 * Convierte un ángulo de grados a radianes.
 * 
 * @param grados ángulo en grados
 * @return valor del ángulo en radianes
 */
    public static double gradosARadianes(double grados) {
        return grados * Math.PI / 180;
    }

 /**
 * Convierte un ángulo expresado en grados, minutos y segundos a radianes.
 * 
 * @param grados grados del ángulo
 * @param minutos minutos del ángulo
 * @param segundos segundos del ángulo
 * @return valor del ángulo en radianes
 */
    public static double gradosARadianes(int grados, int minutos, int segundos) {
        return gradosARadianes(grados + (minutos / 60.0) + (segundos / 3600.0));
    }

/**
 * Convierte una temperatura de grados Celsius a Fahrenheit.
 * 
 * @param celsius temperatura en grados Celsius
 * @return temperatura convertida a Fahrenheit
 */  
    public static double celsiusAFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

/**
 * Convierte una temperatura de Fahrenheit a Celsius.
 * 
 * @param fahrenheit temperatura en grados Fahrenheit
 * @return temperatura convertida a Celsius
 */
    public static double fahrenheitACelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

/**
 * Calcula el área de un círculo.
 * 
 * @param radio radio del círculo
 * @return área del círculo
 */
    public static double areaCirculo(double radio) {
        return Math.PI * alCuadrado(radio);
    }

/**
 * Calcula la longitud de una circunferencia.
 * 
 * @param radio radio de la circunferencia
 * @return longitud de la circunferencia
 */
    public static double longitudCircunferencia(double radio) {
        return 2 * Math.PI * radio;
    }

/**
 * Calcula el cuadrado de un número.
 * 
 * @param num número que se quiere elevar al cuadrado
 * @return resultado del número elevado al cuadrado
 */
    public static double alCuadrado(double num) {
        return Math.pow(num, 2.0);
    }

/**
 * Calcula la hipotenusa de un triángulo rectángulo.
 * 
 * @param cateto1 longitud del primer cateto
 * @param catetoB longitud del segundo cateto
 * @return longitud de la hipotenusa
 */
    public static double hipotenusa(double cateto1, double catetoB) {
        return Math.sqrt(alCuadrado(cateto1) + alCuadrado(catetoB));
    }

/**
 * Calcula un cateto de un triángulo rectángulo a partir de la hipotenusa
 * y el otro cateto.
 * 
 * @param hipotenusa longitud de la hipotenusa
 * @param catetoB longitud del otro cateto
 * @return longitud del cateto calculado
 */
    public static double catetoA(double hipotenusa, double catetoB) {
        return Math.sqrt(alCuadrado(hipotenusa) - alCuadrado(catetoB));
    }

/**
 * Convierte una velocidad de millas por hora a kilómetros por hora.
 * 
 * @param mph velocidad en millas por hora
 * @return velocidad en kilómetros por hora
 */
    public static double mphAKmh(double mph) {
        return mph * 1.60934;
    }

/**
 * Convierte una velocidad de kilómetros por hora a millas por hora.
 * 
 * @param kmh velocidad en kilómetros por hora
 * @return velocidad en millas por hora
 */
    public static double kmhAMph(double kmh) {
        return kmh / 1.60934;
    }

}
