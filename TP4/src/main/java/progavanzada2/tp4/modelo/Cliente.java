/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package progavanzada2.tp4.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ms_ma
 */
public class Cliente {
    private String nombre;
    private String apellido;
    private String dni;
    private String direccion;
    private String telefono;
    private List<Factura> facturas = new ArrayList<>();

    public Cliente(String nombre, String apellido, String dni, String direccion, String telefono) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getDni() {
        return dni;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public List<Factura> getFacturas() {
        return facturas;
    }

    public void agregarFactura(Factura factura) {
        this.facturas.add(factura);
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    @Override
    public String toString(){
        return this.nombre + " " + this.apellido + ". DNI " + this.dni;
    }
}
