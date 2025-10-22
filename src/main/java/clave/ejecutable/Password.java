/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clave.ejecutable;
import java.util.Random;
/**
 *
 * @author HP
 */

public class Password {
    private int longitud;
    private String contrasena;
   
    public Password() {
        this.longitud = 8;
        this.contrasena = "";
    }
    
    public Password(int longitud) {
        this.longitud = longitud;
        this.contrasena = "";
        generarPassword();
    }
    
    public boolean esFuerte() {
        int mayusculas = 0;
        int minusculas = 0;
        int numeros = 0;
        
        for (int i = 0; i < contrasena.length(); i++) {
            char c = contrasena.charAt(i);
            
            if (Character.isUpperCase(c)) {
                mayusculas++;
            } else if (Character.isLowerCase(c)) {
                minusculas++;
            } else if (Character.isDigit(c)) {
                numeros++;
            }
        }
        return (mayusculas > 2 && minusculas > 1 && numeros > 5);
    }
   
    public void generarPassword() {
        Random random = new Random();
        StringBuilder password = new StringBuilder();
        
        String mayusculas = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String minusculas = "abcdefghijklmnopqrstuvwxyz";
        String numeros = "0123456789";
        String todosCaracteres = mayusculas + minusculas + numeros;
        
        for (int i = 0; i < longitud; i++) {
            int index = random.nextInt(todosCaracteres.length());
            password.append(todosCaracteres.charAt(index));
        }
        
        this.contrasena=password.toString();
    }

    public String getContrasena() {
        return contrasena;
    }
}