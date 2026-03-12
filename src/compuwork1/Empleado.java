/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package compuwork1;

/**
 *
 * @author jm-em
 */
public class Empleado {

    private int id;
    private String nombre;
    private String cargo;
    private double salario;
    private Departamento departamento;

    // Constructor
    public Empleado(int id, String nombre, String cargo, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.cargo = cargo;
        this.salario = salario;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCargo() {
        return cargo;
    }

    public double getSalario() {
        return salario;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void asignarDepartamento(Departamento departamento) throws Exception {
        if (departamento == null) {
            throw new Exception("El departamento no puede ser nulo");
        }
        this.departamento = departamento;
    }

    public void mostrarInformacion() {
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salario: " + salario);
        if (departamento != null) {
            System.out.println("Departamento: " + departamento.getNombre());
        }
    }
}

