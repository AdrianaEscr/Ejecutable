/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package clave.ejecutable;
import java.util.Scanner;
/**
 *
 * @author HP
 */

public class Ejecutable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduce la cantidad de contrasenas a generar: ");
        int n = scanner.nextInt();
        System.out.print("Introduce la longitud de las contrasenas: ");
        int longitud = scanner.nextInt();
    
        Password[] passwords = new Password[n];
        boolean[] esFuerteArray = new boolean[n];
        
        for (int i = 0; i < n; i++) {
            passwords[i] = new Password(longitud);
            esFuerteArray[i] = passwords[i].esFuerte();
        }
        
        System.out.println("Resultados:\n");
        System.out.println("Contrasena / Es Fuerte");
        System.out.println("-------------------------");
        
        for (int i = 0; i < n; i++) {
            System.out.println(passwords[i].getContrasena() + "   " + esFuerteArray[i]);
        }
        
        scanner.close();
    }
}