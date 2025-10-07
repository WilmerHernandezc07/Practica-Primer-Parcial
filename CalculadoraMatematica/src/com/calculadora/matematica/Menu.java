/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.calculadora.matematica;

/**
 *
 * @author Owner
 */
import java.util.Scanner;
public class Menu {
    //Metodo principal (main)
    //Aqui se maneja todo el menu de opciones y la logica del programa
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CalculadoraMatematica calculadora = new CalculadoraMatematica();
        
        //variable opcion para poder utilizar el menu
        int opcion;
        
        //Este bucle permite que el Menu se repita hasta que la opcion sea invalidada o seleccione 0 para salir
        do {
            
            System.out.println("=== Calculadora Menu ===");
            System.out.println("1. Ingresar números");
            System.out.println("2. Sumar");
            System.out.println("3. Restar");
            System.out.println("4. Multiplicar");
            System.out.println("5. Dividir");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            
            opcion = sc.nextInt();
            
        //Con este switch se manejan las opciones del Menu 
            switch (opcion) {
                
                case 1:
                    //Aqui el usuario ingresa los numeros
                    System.out.println("Introduzca el primer numero");
                    double numero1 = sc.nextDouble();
                    
                    System.out.println("Introduzca el segundo numero");
                    double numero2 = sc.nextDouble();
                    calculadora.establecerNumeros(numero1, numero2);
                    
                break;
                
                //Opcion para sumar
                case 2:
                    System.out.println("El resultado de la suma es " +calculadora.sumar());
                break;
                
                //Opcion para restar
                case 3:
                    System.out.println("El resultado de la resta es " +calculadora.restar());
                break;
                
                //Opcion para multiplicar
                case 4:
                    System.out.println("El resultado de la multiplicacion " +calculadora.multiplicar());
                break;
                
                //Opcion para dividir
                case 5:
                    System.out.println("El resultado de la division " +calculadora.dividir());
                break;
                
                case 0:
                    System.out.println("Opcion invalida. Por favor elige una opcion nuevamente");
                break;
                
            }
        } while (opcion != 0);  //El programa sigue hasta que el usuario marque 0
            sc.close();
    }
    
}
