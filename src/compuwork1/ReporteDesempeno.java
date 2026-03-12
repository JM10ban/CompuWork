/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package compuwork1;

/**
 *
 * @author jm-em
 */
public class ReporteDesempeno {

    private Empleado empleado;
    private int puntuacion;
    private String comentario;

    public ReporteDesempeno(Empleado empleado, int puntuacion, String comentario) {
        this.empleado = empleado;
        this.puntuacion = puntuacion;
        this.comentario = comentario;
    }

    public void generarReporte() {

        System.out.println("----- REPORTE DE DESEMPENO -----");
        System.out.println("Empleado: " + empleado.getNombre());
        System.out.println("Cargo: " + empleado.getCargo());
        System.out.println("Puntuación: " + puntuacion);
        System.out.println("Comentario: " + comentario);
    }
}
