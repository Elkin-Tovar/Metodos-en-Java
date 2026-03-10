/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.costo_de_un_viaje_en_taxi;

/**
 *
 * @author HOME
 */
public class Costo_de_un_viaje_en_taxi {
    
    
    //Método para calcular el costo de un viaje en taxi
    public static double costoViaje (double kilometrosRecorridos, double costoPorKilometro){
        double total = 0;  
        return total = kilometrosRecorridos * costoPorKilometro;
    }

    public static void main(String[] args) {
        //llamada  al método
        System.out.println(costoViaje(1.3 , 2.5));
    }
}
