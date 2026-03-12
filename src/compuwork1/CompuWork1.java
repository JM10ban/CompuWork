/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package compuwork1;

/**
 *
 * @author jm-em
 */
public class CompuWork1 {

    public static void main(String[] args) {

        try {

            Departamento sistemas = new Departamento(1, "Sistemas");

            Empleado e1 = new Empleado(101, "Juan", "Programador", 3000000);
            Empleado e2 = new EmpleadoTiempoCompleto(102, "Ana", "Analista", 3500000, 500000);

            sistemas.agregarEmpleado(e1);
            sistemas.agregarEmpleado(e2);

            System.out.println("=== EMPLEADOS DEL DEPARTAMENTO ===");
            sistemas.mostrarEmpleados();

            System.out.println("\n=== INFORMACION EMPLEADOS ===");
            e1.mostrarInformacion();
            e2.mostrarInformacion();

            System.out.println("\n=== REPORTE DE DESEMPEÑO ===");
            ReporteDesempeno reporte = new ReporteDesempeno(e1, 90, "Excelente rendimiento");
            reporte.generarReporte();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }
    }
}