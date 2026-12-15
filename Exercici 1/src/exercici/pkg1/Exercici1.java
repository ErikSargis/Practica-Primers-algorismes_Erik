/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercici.pkg1;

import java.util.Scanner;

public class Exercici1 {

    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);

        System.out.print("Com et dius? ");
        String nom = teclat.nextLine();

        System.out.print("Quants anys tens? ");
        int edat = teclat.nextInt();

        System.out.println("Hola " + nom);
        System.out.println("Tens " + edat + " anys.");

        teclat.close();
    }
}