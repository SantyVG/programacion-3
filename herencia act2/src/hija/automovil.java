/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hija;
import java.time.LocalDate;
import padre.vehiculo;
/**
 *
 * @author User
 */
public class automovil extends vehiculo {
    private String marca;
    private String modelo;
    private double precio;

    public automovil(LocalDate fechaFabricacion, String vinChasis, String vinMotor,
                     String marca, String modelo, double precio) {
        super(fechaFabricacion, vinChasis, vinMotor);
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public double getPrecio() {
        return precio;
    }

    public void mostrarDatos() {
        System.out.println("=== Información del Automóvil ===");
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Precio: $" + precio);
        System.out.println("Fecha de fabricación: " + getFechaFabricacion());
        System.out.println("VIN Chasis: " + getVinChasis());
        System.out.println("VIN Motor: " + getVinMotor());
    }
}
