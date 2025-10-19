/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package progavanzada2.tp4.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ms_ma
 */
public class Factura {
    private LocalDate fecha;
    private static long contFacturas = 1;
    private long nroFactura;
    private LetraFactura letra;
    private Cliente cliente;
    private List<Item> items = new ArrayList<>();
    
    public Factura(LetraFactura letra, Cliente cliente, List<Item> items){
        this.cliente = cliente;
        this.fecha = LocalDate.now();
        this.nroFactura = contFacturas++;
        this.letra = letra;
        this.items = items;
    }

    public double informarTotalPagar(){
        double total = 0;
        for (Item item : items) {
            total += item.calcularMonto();
        }
        return total;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<Item> getItems() {
        return items;
    }
    
    public void setLetra(LetraFactura letra) {
        this.letra = letra;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public static long getContFacturas() {
        return contFacturas;
    }

    public long getNroFactura() {
        return nroFactura;
    }

    public LetraFactura getLetra() {
        return letra;
    }
    
}
