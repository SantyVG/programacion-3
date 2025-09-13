/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import hija.automovil;
import java.time.LocalDate;

/**
 *
 * @author User
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        automovil miAuto = new automovil(
                LocalDate.of(2022, 5, 15),
                "CHS4569874562",
                "MTR4587874521",
                "nissan",
                "skyline",
                25000.00
        );

        miAuto.mostrarDatos();
    }
}

