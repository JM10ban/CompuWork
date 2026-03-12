/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package compuwork1;

/**
 *
 * @author jm-em
 */

    import java.util.ArrayList;

public class Departamento {

    private int id;
    private String nombre;
    private ArrayList<Empleado> empleados;

    public Departamento(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.empleados = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarEmpleado(Empleado empleado) throws Exception {
        if (empleado == null) {
            throw new Exception("Empleado inválido");
        }

        empleados.add(empleado);
        empleado.asignarDepartamento(this);
    }

    public void mostrarEmpleados() {
        System.out.println("Departamento: " + nombre);

        for (Empleado e : empleados) {
            System.out.println("- " + e.getNombre());
        }
    }
}

