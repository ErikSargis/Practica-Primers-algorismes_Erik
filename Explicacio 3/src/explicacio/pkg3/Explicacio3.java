/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package explicacio.pkg3;

import java.util.Scanner;

public class Explicacio3 {

    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);

        System.out.print("Introdueix la teva edat: ");
        int edat = teclat.nextInt();

        boolean esMajorEdat = (edat >= 18);

        if (esMajorEdat) {
            System.out.println("Ets major d'edat");
        } else {
            System.out.println("Ets menor d'edat");
        }

        teclat.close();
    }
}
