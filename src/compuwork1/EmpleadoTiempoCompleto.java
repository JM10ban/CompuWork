/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package compuwork1;

/**
 *
 * @author jm-em
 */

    public class EmpleadoTiempoCompleto extends Empleado {

    private double bono;

    public EmpleadoTiempoCompleto(int id, String nombre, String cargo, double salario, double bono) {
        super(id, nombre, cargo, salario);
        this.bono = bono;
    }

    public double calcularSalarioTotal() {
        return getSalario() + bono;
    }
}

