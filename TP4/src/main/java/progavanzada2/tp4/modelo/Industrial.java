/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package progavanzada2.tp4.modelo;

/**
 *
 * @author ms_ma
 */
public class Industrial extends Electricidad {
    private double temperaturaMinima;
    private double temperaturaMaxima;

    public Industrial(double temperaturaMinima, double temperaturaMaxima, double potenciaMaxima, String nombre, double precio) {
        super(nombre, precio, potenciaMaxima);
        this.temperaturaMinima = temperaturaMinima;
        this.temperaturaMaxima = temperaturaMaxima;
    }

    public double getTemperaturaMinima() {
        return temperaturaMinima;
    }

    public double getTemperaturaMaxima() {
        return temperaturaMaxima;
    }

    public void setTemperaturaMinima(double temperaturaMinima) {
        this.temperaturaMinima = temperaturaMinima;
    }

    public void setTemperaturaMaxima(double temperaturaMaxima) {
        this.temperaturaMaxima = temperaturaMaxima;
    }
    
    
}
