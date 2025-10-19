package progavanzada2.tp4.vista;

import progavanzada2.tp4.controlador.FacturaControlador;
import progavanzada2.tp4.modelo.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class VentanaCrearFactura extends JDialog {

    private FacturaControlador controlador;
    private JComboBox<Cliente> comboClientes;
    private JComboBox<Articulo> comboArticulos;
    private JTable tablaItems;
    private DefaultTableModel modeloTabla;
    private JComboBox<String> comboLetra;

    public VentanaCrearFactura(Frame parent, boolean modal, FacturaControlador controlador) {
        super(parent, modal);
        this.controlador = controlador;
        initComponents();
    }

    private void initComponents() {
        setTitle("Crear Factura");
        setLayout(new BorderLayout());

        JPanel panelSuperior = new JPanel(new GridLayout(3, 2));

        // Cargar dinámicamente los clientes y artículos desde el controlador
        comboClientes = new JComboBox<>(controlador.getClientes().toArray(new Cliente[0]));
        comboClientes.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Cliente) {
                    setText(value.toString());
                }
                return this;
            }
        });

        comboArticulos = new JComboBox<>(controlador.getArticulos().toArray(new Articulo[0]));
        comboArticulos.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Articulo) {
                    setText(value.toString());
                }
                return this;
            }
        });

        comboLetra = new JComboBox<>(new String[]{"A", "B", "C"});

        panelSuperior.add(new JLabel("Cliente:"));
        panelSuperior.add(comboClientes);
        panelSuperior.add(new JLabel("Artículo:"));
        panelSuperior.add(comboArticulos);
        panelSuperior.add(new JLabel("Letra:"));
        panelSuperior.add(comboLetra);

        add(panelSuperior, BorderLayout.NORTH);

        modeloTabla = new DefaultTableModel(new String[]{"Artículo", "Precio", "Cantidad"}, 0);
        tablaItems = new JTable(modeloTabla);
        add(new JScrollPane(tablaItems), BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnAgregarItem = new JButton("Agregar Item");
        JButton btnGuardarFactura = new JButton("Guardar Factura");
        panelInferior.add(btnAgregarItem);
        panelInferior.add(btnGuardarFactura);
        add(panelInferior, BorderLayout.SOUTH);

        btnAgregarItem.addActionListener(e -> agregarItem());
        btnGuardarFactura.addActionListener(e -> guardarFactura());

        pack();
        setLocationRelativeTo(null);
    }

    private void agregarItem() {
        Articulo articulo = (Articulo) comboArticulos.getSelectedItem();
        if (articulo == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un artículo", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String cantidadStr = JOptionPane.showInputDialog(this, "Ingrese la cantidad:");
        if (cantidadStr == null) {
            return; // Usuario canceló
        }
        
        try {
            int cantidad = Integer.parseInt(cantidadStr);
            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor a 0", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            modeloTabla.addRow(new Object[]{
                articulo.getNombre(),
                articulo.getPrecio(),
                cantidad
            });
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Cantidad inválida.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void guardarFactura() {
        Cliente cliente = (Cliente) comboClientes.getSelectedItem();
        if (cliente == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un cliente", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        LetraFactura letra = LetraFactura.valueOf((String) comboLetra.getSelectedItem());
        if (modeloTabla.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Debe agregar al menos un ítem", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        List<Item> items = new ArrayList<>();
        for (int i = 0; i < modeloTabla.getRowCount(); i++) {
            String nombreArticulo = (String) modeloTabla.getValueAt(i, 0);
            double precio = (double) modeloTabla.getValueAt(i, 1);
            int cantidad = (int) modeloTabla.getValueAt(i, 2);
            
            // Buscar el artículo en el combo
            Articulo articuloEncontrado = null;
            for (int j = 0; j < comboArticulos.getItemCount(); j++) {
                Articulo art = comboArticulos.getItemAt(j);
                if (art.getNombre().equals(nombreArticulo) && art.getPrecio() == precio) {
                    articuloEncontrado = art;
                    break;
                }
            }
            
            if (articuloEncontrado != null) {
                items.add(new Item(articuloEncontrado, cantidad));
            }
        }
        
        controlador.crearFactura(cliente, letra, items);
        JOptionPane.showMessageDialog(this, "Factura creada exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }
}