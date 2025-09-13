/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Main;

import Clases.Animales;
import java.time.LocalDate;

/**
 *
 * @author Emil
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       
        LocalDate cumple = LocalDate.of(2020, 1, 20); 
        LocalDate vacuna = LocalDate.of(2022, 1, 20); 
        
        Animales animal = new Animales("Pikachu", 10, "Duban", cumple, vacuna);

        System.out.println("Nombre: " + animal.getNombre());
        System.out.println("Peso: " + animal.getPeso() + " kg");
        System.out.println("Propietario: " + animal.getPropietario());
        System.out.println("Cumpleaños: " + animal.getFecha_cumpleaños());
        System.out.println("Última vacuna: " + animal.getFecha_ultima_vacuna());
    }
}