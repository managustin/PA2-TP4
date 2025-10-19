/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package progavanzada2.tp4.app;

import java.util.ArrayList;
import java.util.List;
import javax.swing.SwingUtilities;
import progavanzada2.tp4.modelo.Cliente;
import progavanzada2.tp4.modelo.Domiciliaria;
import progavanzada2.tp4.modelo.Factura;
import progavanzada2.tp4.modelo.Herramienta;
import progavanzada2.tp4.modelo.Item;
import progavanzada2.tp4.modelo.LetraFactura;
import progavanzada2.tp4.vista.VentanaPrincipal;

/**
 *
 * @author ms_ma
 */
public class Main {

    public static void main(String[] args) {
        
        /*  prueba manual*/
        Cliente c1 = new Cliente("Agustin", "Mango", "11111111", "direccion", "+54-3764-123456");
        
        //Items a agregar en una factura
        List<Item> items = new ArrayList<>();

        Domiciliaria dom1 = new Domiciliaria("Taladro Black&Decker", 100.0, 800.0);
        Item i1 = new Item(dom1, 2);
        Herramienta h1 = new Herramienta("Martillo", 10.5, "Un martillo piola");
        Item i2 = new Item(h1, 5);
        
        items.add(i1);
        items.add(i2);
        
        //   se crea la factura y se agregan los items
        Factura f1 = new Factura(LetraFactura.B, c1, items);
        c1.agregarFactura(f1);
        
        System.out.println("f1 tiene el numero " + f1.getNroFactura());
        System.out.println("f1 tiene la letra " + f1.getLetra());
        
        for(Factura factura : c1.getFacturas()){
            System.out.println("\nFactura " + factura.getNroFactura() + ", letra " + factura.getLetra() + ", fecha: " + factura.getFecha());
            for(Item item : factura.getItems()){
                System.out.println(item.getArticulo().getNombre() + ", cantidad: "+ item.getCantidad() + ". Subtotal: " + item.calcularMonto());
            }
            System.out.println("El total de la factura es " + factura.informarTotalPagar());
        }

        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal v = new VentanaPrincipal();
            v.setLocationRelativeTo(null);
            v.setVisible(true);
        });
    }
}
