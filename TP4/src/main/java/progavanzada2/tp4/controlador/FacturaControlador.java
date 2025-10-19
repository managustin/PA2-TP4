package progavanzada2.tp4.controlador;

import progavanzada2.tp4.modelo.*;
import java.util.*;
import java.util.stream.Collectors;

public class FacturaControlador {

    private List<Factura> facturas = new ArrayList<>();
    private List<Cliente> clientes;
    private List<Articulo> articulos;

    public FacturaControlador(List<Cliente> clientes, List<Articulo> articulos) {
        this.clientes = clientes;
        this.articulos = articulos;
    }

    public void crearFactura(Cliente cliente, LetraFactura letra, List<Item> items) {
        Factura nuevaFactura = new Factura(letra, cliente, items);
        facturas.add(nuevaFactura);
    }

    public List<Factura> listarFacturasOrdenadasPorFecha() {
        return facturas.stream()
                .sorted(Comparator.comparing(Factura::getFecha))
                .collect(Collectors.toList());
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public List<Articulo> getArticulos() {
        return articulos;
    }
}