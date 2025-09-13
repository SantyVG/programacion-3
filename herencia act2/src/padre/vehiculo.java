/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package padre;

import java.time.LocalDate;

/**
 *
 * @author User
 */
public class vehiculo {
    private LocalDate fechaFabricacion;
    private String vinChasis;
    private String vinMotor;

    public vehiculo(LocalDate fechaFabricacion, String vinChasis, String vinMotor) {
        this.fechaFabricacion = fechaFabricacion;
        this.vinChasis = vinChasis;
        this.vinMotor = vinMotor;
    }

    public LocalDate getFechaFabricacion() {
        return fechaFabricacion;
    }
    public String getVinChasis() {
        return vinChasis;
    }
    public String getVinMotor() {
        return vinMotor;
    }
}
