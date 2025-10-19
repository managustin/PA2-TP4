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
import progavanzada2.tp4.modelo.Articulo;
import progavanzada2.tp4.vista.PanelArticulos;
import progavanzada2.tp4.vista.VentanaAgregarArticulo;
import progavanzada2.tp4.vista.VentanaEditarArticulo;
import progavanzada2.tp4.vista.VentanaConfirmarEliminarArticulo;

/**
 *
 * @author ms_ma
 */
public class ArticuloControlador {
    private final PanelArticulos vista;
    private List<Articulo> articulos = new ArrayList<>();
    private List<Articulo> articulosFiltrados = new ArrayList<>();
    
    public List<Articulo> getArticulos() {
        return new ArrayList<>(articulos);
    }

    
    public ArticuloControlador(PanelArticulos vista){
        this.vista = vista;
        this.articulos = new ArrayList<>();
        System.out.println("DEBUG: ClienteControlador creado: " + this);
        
        
        articulos.add(new Articulo("Lampara LED", 3500.50));
        articulos.add(new Articulo("Cable HDMI 2m", 1200.00));
        articulos.add(new Articulo("Mouse inalámbrico", 4800.75));
        articulos.add(new Articulo("Teclado mecánico", 15500.00));
        articulos.add(new Articulo("Monitor 24 pulgadas", 89999.99));
        
        // Mostrar la lista en la vista
        
        vista.mostrarArticulos(articulos);
        articulosFiltrados = new ArrayList<>(articulos);
        vista.mostrarArticulos(articulosFiltrados);

        
        // Escuchar el botón agregar
        vista.getBtnAgregarArticulo().addActionListener(e -> abrirVentanaAgregar());
        
        // Escuchar al botón editar
        vista.getBtnEditar().addActionListener(e -> editarArticuloSeleccionado());
        
        // Escuchar botón eliminar
        vista.getBtnEliminarArticulo().addActionListener(e -> eliminarArticuloSeleccionado());
        
        
        //Buscar articulo por nombre
        vista.getTxtBuscar().addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String nombre = vista.getTxtBuscar().getText().trim();
                if (nombre.isEmpty()) {
                    articulosFiltrados = new ArrayList<>(articulos);
                } else {
                    articulosFiltrados = articulos.stream()
                            .filter(a -> a.getNombre().contains(nombre))
                            .collect(Collectors.toList());
                }
                vista.mostrarArticulos(articulosFiltrados);
            }
        });
    }
    
    private void abrirVentanaAgregar(){
        VentanaAgregarArticulo ventana = new VentanaAgregarArticulo(null, true);  //(null significa que no tiene una ventana "padre" y true lo hace modal).
        ventana.setVisible(true);
        
        Articulo nuevo = ventana.getArticuloCreado();
        if(nuevo != null){
            // 1. Limpiamos el campo de búsqueda
            vista.getTxtBuscar().setText("");
            
            // 2. Agregamos el nuevo articulo
            articulos.add(nuevo);
            
            // 3. Actualizamos la lista filtrada con todos los articulos
            articulosFiltrados = new ArrayList<>(articulos);
            
            // 4. Actualizamos la vista
            vista.mostrarArticulos(articulosFiltrados);
        }
    }

    private void editarArticuloSeleccionado() {
        int fila = vista.getListaArticulos().getSelectedIndex();
        if (fila >= 0) {
            Articulo seleccionado = articulosFiltrados.get(fila);

            VentanaEditarArticulo ventana = new VentanaEditarArticulo(null, true);
            ventana.setArticulo(seleccionado);
            ventana.setVisible(true);

            vista.mostrarArticulos(articulosFiltrados); // refresca la lista
        } else {
            JOptionPane.showMessageDialog(null, "Seleccione un artículo primero.");
        }
    }
    
    
    private void eliminarArticuloSeleccionado() {
        int indice = vista.getListaArticulos().getSelectedIndex();

        if (indice >= 0) {
            // Obtener el artículo correcto desde la lista filtrada
            Articulo seleccionado = articulosFiltrados.get(indice);

            // Mostrar ventana de confirmación
            VentanaConfirmarEliminarArticulo ventanaConfirmar = new VentanaConfirmarEliminarArticulo(null, true);
            ventanaConfirmar.setVisible(true);

            // Si el usuario confirma, eliminar del modelo
            if (ventanaConfirmar.isConfirmado()) {
                // 1. Primero limpiamos el campo de búsqueda
                vista.getTxtBuscar().setText("");

                // 2. Eliminamos el artículo
                articulos.remove(seleccionado);

                // 3. Actualizamos la lista filtrada con todos los artículos
                articulosFiltrados = new ArrayList<>(articulos);

                // 4. Actualizamos la vista
                vista.mostrarArticulos(articulosFiltrados);

                // 5. Mostramos el mensaje
                JOptionPane.showMessageDialog(null, "Artículo eliminado correctamente.");
            }

        } else {
            JOptionPane.showMessageDialog(null, "Seleccione un artículo primero.");
        }
    }
    
}
