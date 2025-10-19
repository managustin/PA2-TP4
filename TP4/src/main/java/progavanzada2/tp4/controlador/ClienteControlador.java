/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package progavanzada2.tp4.controlador;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.JOptionPane;
import progavanzada2.tp4.modelo.Cliente;
import progavanzada2.tp4.vista.PanelClientes;
import progavanzada2.tp4.vista.VentanaAgregarCliente;
import progavanzada2.tp4.vista.VentanaConfirmarEliminarCliente;
import progavanzada2.tp4.vista.VentanaEditarCliente;

/**
 *
 * @author ms_ma
 */
public class ClienteControlador {
    private final PanelClientes vista;
    private List<Cliente> clientes = new ArrayList<>();
    private List<Cliente> clientesFiltrados = new ArrayList<>();
    
    public List<Cliente> getClientes() {
        return new ArrayList<>(clientes);
    }

    
    public ClienteControlador(PanelClientes vista){
        this.vista = vista;
        this.clientes = new ArrayList<>();
        System.out.println("DEBUG: ClienteControlador creado: " + this);

        
        // Para probar, agrego algunos clientes de ejemplo
        clientes.add(new Cliente("Juan", "Pérez", "12345678", "Calle Falsa 123", "1111-1111"));
        clientes.add(new Cliente("Ana", "Gómez", "87654321", "Av. Siempreviva 742", "2222-2222"));
        clientes.add(new Cliente("Roberto", "a", "66555444", "Av. Chacabuco", "3333-3333"));
        
        // Mostrar la lista en la vista
        
        vista.mostrarClientes(clientes);
        clientesFiltrados = new ArrayList<>(clientes);
        vista.mostrarClientes(clientesFiltrados);

        
        // Escuchar el botón agregar
        vista.getBtnAgregarCliente().addActionListener(e -> abrirVentanaAgregar());
        
        // Escuchar al botón editar
        vista.getBtnEditar().addActionListener(e -> editarClienteSeleccionado());
        
        // Escuchar botón eliminar
        vista.getBtnEliminarCliente().addActionListener(e -> eliminarClienteSeleccionado());
        
        
        //Buscar cliente por DNI
        vista.getTxtBuscar().addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String dni = vista.getTxtBuscar().getText().trim();
                if (dni.isEmpty()) {
                    clientesFiltrados = new ArrayList<>(clientes);
                } else {
                    clientesFiltrados = clientes.stream()
                            .filter(c -> c.getDni().contains(dni))
                            .collect(Collectors.toList());
                }
                vista.mostrarClientes(clientesFiltrados);
            }
        });
    }
    
    private void abrirVentanaAgregar(){
        VentanaAgregarCliente ventana = new VentanaAgregarCliente(null, true);  //(null significa que no tiene una ventana "padre" y true lo hace modal).
        ventana.setVisible(true);
        
        Cliente nuevo = ventana.getClienteCreado();
        if(nuevo != null){
            // 1. Limpiamos el campo de búsqueda
            vista.getTxtBuscar().setText("");
            
            // 2. Agregamos el nuevo cliente
            clientes.add(nuevo);
            
            // 3. Actualizamos la lista filtrada con todos los clientes
            clientesFiltrados = new ArrayList<>(clientes);
            
            // 4. Actualizamos la vista
            vista.mostrarClientes(clientesFiltrados);
        }
    }

    private void editarClienteSeleccionado() {
        int fila = vista.getListaClientes().getSelectedIndex();
        if (fila >= 0) {
            Cliente seleccionado = clientesFiltrados.get(fila);

            VentanaEditarCliente ventana = new VentanaEditarCliente(null, true);
            ventana.setCliente(seleccionado);
            ventana.setVisible(true);

            vista.mostrarClientes(clientesFiltrados); // refresca la lista
        } else {
            JOptionPane.showMessageDialog(null, "Seleccione un cliente primero.");
        }
    }
    
    
    private void eliminarClienteSeleccionado() {
        int indice = vista.getListaClientes().getSelectedIndex();

        if (indice >= 0) {
            // Obtener el cliente correcto desde la lista filtrada
            Cliente seleccionado = clientesFiltrados.get(indice);

            // Mostrar ventana de confirmación
            VentanaConfirmarEliminarCliente ventanaConfirmar = new VentanaConfirmarEliminarCliente(null, true);
            ventanaConfirmar.setVisible(true);

            // Si el usuario confirma, eliminar del modelo
            if (ventanaConfirmar.isConfirmado()) {
                    // 1. Primero limpiamos el campo de búsqueda
                    vista.getTxtBuscar().setText("");
                    
                    // 2. Eliminamos el cliente
                    clientes.remove(seleccionado);
                    
                    // 3. Actualizamos la lista filtrada con todos los clientes
                    clientesFiltrados = new ArrayList<>(clientes);
                    
                    // 4. Actualizamos la vista
                    vista.mostrarClientes(clientesFiltrados);
                    
                    // 5. Mostramos el mensaje
                    JOptionPane.showMessageDialog(null, "Cliente eliminado correctamente.");
            }

        } else {
            JOptionPane.showMessageDialog(null, "Seleccione un cliente primero.");
        }
    }

    
}
                