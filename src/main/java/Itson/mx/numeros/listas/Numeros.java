/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Itson.mx.numeros.listas;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
/**
 *
 * @author torre
 */
public class Numeros {

    public static void main(String[] args) {
        List<Integer> numeros = new ArrayList<>();
        Random aleatorio = new Random();
        
        for (int i = 0; i < 10; i++) {
            int num = aleatorio.nextInt(100); 
            numeros.add(num);
        }
         int total = 0;
        for(int n : numeros){
             total += n ;
        }
        
        double promedio = (double) total / numeros.size();
         
        List<Integer> pares = new ArrayList<>();
        List<Integer> primos = new ArrayList<>();
         
        
        for (int n : numeros) {
    
        if (n % 2 == 0) pares.add(n);

  
        if (n <= 1) continue;

    
        int c;
        for (c = 2; c < n; c++) {
        if (n % c == 0) {
            break;
        }
        }
    
        if (c == n) primos.add(n);
        }
        
        int minimo = Collections.min(numeros);
        int maximo = Collections.max(numeros);
        
        
        
        System.out.println("Lista de numeros aleatorios: " + numeros);
        System.out.println("Promedio: " + promedio);
        System.out.println("Numeros pares: " + pares);
        System.out.println("Numeros primos: " + primos);  
        System.out.println("Valor maximo: " + maximo);
        System.out.println("Valor minimo: " + minimo);
}                     
}
                      