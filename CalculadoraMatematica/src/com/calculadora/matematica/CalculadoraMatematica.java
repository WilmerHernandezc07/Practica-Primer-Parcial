/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.calculadora.matematica;

/**
 *
 * @author Owner
 */

/**
 * Clase CalculadoraMatematica
 * Esta clase permite realizar operaciones matemáticas básicas como suma, resta,
 * multiplicación y división. Todo  eso se maneja desde un menú en consola.
 */
public class CalculadoraMatematica {
        
        //Aqui estan los atributos privados para guardar los dos numeros
        private double numero1;
        private double numero2;
        
        /**
        * Constructor
        * Inicia los numeros en 0
        */
        public CalculadoraMatematica() {
            this.numero1 = 0;
            this.numero2 = 0;
        }
        
        /**
        * Metodo para establecer los dos numeros que se van a usar en las operaciones
        */
        public void establecerNumeros(double numero1, double numero2) {
            this.numero1 = numero1;
            this.numero2 = numero2;
        }
        
        /**
        * Metodo para sumar los dos números.
        * @return resultado de la suma
        */
        public double sumar() {
            return numero1 + numero2;
        }
        
        
        /**
        * Metodo para restar los dos números.
        * @return resultado de la resta
        */
        public double restar() {
            return numero1 - numero2;
        }
        
        /**
        * Metodo para multiplicar los dos números.
        * @return resultado de la multiplicacion
        */
        public double multiplicar() {
            return numero1 * numero2;
        }
        
        /**
        * Metodo para dividir los dos números.
        * @return resultado de la division
        */
        public double dividir() {
            if (numero2 == 0) {
                 
                System.out.println("No se puede dividir entre cero");
            }
             
            return numero1 / numero2;
    
    }
    
}
