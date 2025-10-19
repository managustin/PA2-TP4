/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package progavanzada2.tp4.modelo;

/**
 *
 * @author ms_ma
 */
public class Electricidad extends Articulo {
    private double potenciaMaxima;

    public Electricidad(String nombre, double precio, double potenciaMaxima) {
        super(nombre, precio);
        this.potenciaMaxima = potenciaMaxima;
    }
    
}
