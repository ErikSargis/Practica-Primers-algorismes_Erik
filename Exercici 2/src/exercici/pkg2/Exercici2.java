/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercici.pkg2;

/**
 *
 * @author Argo26
 */
import java.util.Scanner;
public class Exercici2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);

        System.out.print("Introdueix el primer nombre decimal: ");
        double num1 = teclat.nextDouble();

        System.out.print("Introdueix el segon nombre decimal: ");
        double num2 = teclat.nextDouble();

        double suma = num1 + num2;
        double multiplicacio = num1 * num2;

        System.out.println("La suma es: " + suma);
        System.out.println("La multiplicacio es: " + multiplicacio);

        teclat.close();
    }
 }
    

