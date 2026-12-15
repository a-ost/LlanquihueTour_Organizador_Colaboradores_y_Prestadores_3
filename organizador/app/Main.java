package cl.llanquihuetour.organizador.app;

import cl.llanquihuetour.organizador.data.GestorEntidades;
import cl.llanquihuetour.organizador.data.TourArchivo;
import cl.llanquihuetour.organizador.model.*;
import cl.llanquihuetour.organizador.util.RutInvalidoException;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class Main extends JFrame {

    private JTextField txtNombre = new JTextField(5);
    private JTextField txtRUT = new JTextField(5);
    private JTextField txtTelefono = new JTextField(5);
    private JTextField txtCalle = new JTextField(5);
    private JTextField txtNumero = new JTextField(5);
    private JTextField txtIdioma =new JTextField(5);
    private JTextField txtComuna = new JTextField(5);
    private JTextField txtSector = new JTextField(5);
    private JTextField txtServicio = new JTextField(5);
    private JTextField txtTarifa = new JTextField(5);
    private final JTextArea areaResultado = new JTextArea();

    private final String archivo = "Gestor.txt";
    private final GestorEntidades gestor = new GestorEntidades();
    private final TourArchivo tourArchivo = new TourArchivo();

    private JButton btnSalir;
    private JButton btnGuia;
    private JButton btnOperador;
    private JButton btnResumen;
    private JButton btnAceptar;
    private JButton btnCancelar;
    private JButton btnLimpiarPantalla;

    private String tipoSeleccionado = "GUIA";


    public Main() {
        setTitle("Gestor Llanquihue Tour");
        setSize(1920,1080);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        inicializar();
        configurarEventos();
        cargarDatosIniciales();

    }

    private void inicializar() {

    }

    {
        JPanel panelPrincipal = new JPanel(new BorderLayout(3,3));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));

        JPanel panelFormulario = new JPanel();
        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(txtNombre);
        panelFormulario.add(new JLabel("Rut:"));
        panelFormulario.add(txtRUT);
        panelFormulario.add(new JLabel("Telefono:"));
        panelFormulario.add(txtTelefono);
        panelFormulario.add(new JLabel("Calle:"));
        panelFormulario.add(txtCalle);
        panelFormulario.add(new JLabel("Comuna:"));
        panelFormulario.add(txtComuna);
        panelFormulario.add(new JLabel("Numero:"));
        panelFormulario.add(txtNumero);
        panelFormulario.add(new JLabel("Idiomas"));
        panelFormulario.add(txtIdioma);
        panelFormulario.add(new JLabel("Servicio:"));
        panelFormulario.add(txtServicio);
        panelFormulario.add(new JLabel("Sector:"));
        panelFormulario.add(txtSector);
        panelFormulario.add(new JLabel("Tarifa por persona"));
        panelFormulario.add(txtTarifa);


        panelPrincipal.add(panelFormulario, BorderLayout.NORTH);

        JPanel panelcentro = new JPanel(new BorderLayout(6,6));

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 6 ,4 ));
        btnGuia = new JButton("Nuevo Guía");
        btnOperador = new JButton("Nuevo Operador");
        btnAceptar = new JButton("Registrar");
        btnCancelar = new JButton("Cancelar");
        btnResumen = new JButton("Resumen");
        btnLimpiarPantalla = new JButton("Limpiar Pantalla");
        btnSalir = new JButton("Salir");

        panelBotones.add(btnGuia);
        panelBotones.add(btnOperador);
        panelBotones.add(btnCancelar);
        panelBotones.add(btnAceptar);
        panelBotones.add(btnResumen);
        panelBotones.add(btnLimpiarPantalla);
        panelBotones.add(btnSalir);

        panelcentro.add(panelBotones, BorderLayout.NORTH);
        panelcentro.add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        panelPrincipal.add(panelcentro, BorderLayout.CENTER);
        add(panelPrincipal);

        actualizar();

    }

    private void configurarEventos() {
        btnGuia.addActionListener(e -> {
            tipoSeleccionado = "GUIA";
            actualizar();
        });

        btnOperador.addActionListener(e -> {
            tipoSeleccionado = "OPERADOR";
            actualizar();
        });

        btnAceptar.addActionListener(e -> registrarEntidad());
        btnCancelar.addActionListener(e -> limpiarCampos());
        btnResumen.addActionListener(e -> mostrarResumen());
        btnLimpiarPantalla.addActionListener(e -> areaResultado.setText(""));
        btnSalir.addActionListener(e -> salir());

    }

    private void actualizar(){
        boolean Guia = "GUIA".equals(tipoSeleccionado);
        txtIdioma.setEnabled(Guia);
        txtSector.setEnabled(Guia);
        txtServicio.setEnabled(!Guia);
        txtTarifa.setEnabled(!Guia);

        areaResultado.append("Modo: " + (Guia ? "Guía turístico" : "Operador")+ "\n");

    }





    private void cargarDatosIniciales() {

        try {
            Direccion d1 = new Direccion("Av. Francisco Iero", "Llanquihue", 2025);
            Direccion d2 = new Direccion("Elton Charquican", "Puerto Varas", 45);
            Direccion d3 = new Direccion("Ruta v-55 km 9", "Llanquihue", 11);
            Direccion d4 = new Direccion("Fernando Acosta", "Puerto Montt", 78);

            Guias guia = new Guias("Fabiola Puentes", "19.564.231-2", "994651327", d1, "Español, Ingles", "Lago Llanquihue");
            Operadores operador = new Operadores("Lucia Dacus", "19.785.123-2", "99785351", d2.toString(), "Paseo en kayak", 1500);
            ProvAlojamiento alojamiento = new ProvAlojamiento("Cabañas Elton Gatito", "85.246.167-8", "99544628", d3, "Cabañas", 5, 12500);
            ProvTransporte transporte = new ProvTransporte("Transportes patito", "78.124.333-6", "224568943", d4, "Bus", 55, 1000);

            guia.setSector("Frutilalr");
            operador.setServicio("Canopi");

           gestor.agregarColaboradores();
           gestor.agregarProveedores(List.of(alojamiento,transporte));

           gestor.agregarColaboradores();
           gestor.agregarProveedores(tourArchivo.cargarProveedores(Path.of("datps", "proveedores.csv")));

            mostrarResumen();
        } catch (IllegalArgumentException | RutInvalidoException error) {
            JOptionPane.showMessageDialog(this, "Error de validación: " + error.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IOException error) {
            areaResultado.setText("Aviso: no se cargaron archivos CSV (" + error.getMessage() + ").\n");
        }
    }

    private void registrarEntidad() {
        String nombre = txtNombre.getText().trim();
        String rut = txtRUT.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String calle = txtCalle.getText().trim();
        String sector = txtSector.getText().trim();

        if (nombre.isEmpty() || rut.isEmpty() || telefono.isEmpty() || calle.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa Nombre, RUT, Teléfono y Calle.", "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int numero;
        try {
            numero = Integer.parseInt(txtNumero.getText().trim());
            if (numero <= 0) {
                throw new IllegalArgumentException("El número debe ser mayor que cero.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El número de dirección debe ser numérico.", "Dato inválido", JOptionPane.ERROR_MESSAGE);
            txtNumero.requestFocus();
            return;
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Dato inválido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Direccion direccion = new Direccion(calle, sector.isEmpty() ? "Llanquihue" : sector, numero);

            if ("GUIA".equals(tipoSeleccionado)) {
                String idioma = txtIdioma.getText().trim();
                if (idioma.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Ingresa al menos un idioma para el guía.", "Dato requerido", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                Guias nuevoGuia = new Guias(nombre, rut, telefono, direccion, idioma, sector.isEmpty() ? "Llanquihue" : sector);
                gestor.agregarColaboradores();
                guardarLineaEnArchivo("GUIA;" + nombre + ";" + rut + ";" + telefono + ";" + direccion + ";" + idioma);
                areaResultado.setText("Guía registrado correctamente:\n" + nuevoGuia + "\n");
            } else {
                String servicio = txtServicio.getText().trim();
                int tarifa = Integer.parseInt(txtTarifa.getText().trim().replace(",", "."));
                if (servicio.isEmpty() || tarifa <= 0) {
                    JOptionPane.showMessageDialog(this, "Ingresa un servicio y una tarifa mayor a 0.", "Dato inválido", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                Operadores nuevoOperador = new Operadores(nombre, rut, telefono, direccion.toString(), servicio, tarifa);
                gestor.agregarColaboradores();
                guardarLineaEnArchivo("OPERADOR;" + nombre + ";" + rut + ";" + telefono + ";" + direccion + ";" + servicio + ";" + tarifa);
                areaResultado.setText("Operador registrado correctamente:\n" + nuevoOperador + "\n");
            }

            limpiarCampos();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La tarifa debe ser un valor numérico válido.", "Dato inválido", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException | RutInvalidoException ex) {
            JOptionPane.showMessageDialog(this, "Error de validación: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarResumen() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== COLABORADORES ===\n");
        sb.append("=== PROVEEDORES ===\n");
        for (Proveedor p : gestor.listarProveedores()) {
            sb.append(p).append("\n");
        }
        areaResultado.setText(sb.toString());
    }

    private void guardarLineaEnArchivo(String linea) {
        String archivoSalida = "";
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivoSalida, true))) {
            bw.write(linea);
            bw.newLine();
        } catch (IOException ex) {
            
            JOptionPane.showMessageDialog(this, "No se pudo escribir en " + archivoSalida + ": " + ex.getMessage(), "Error de archivo", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtRUT.setText("");
        txtTelefono.setText("");
        txtCalle.setText("");
        txtNumero.setText("");
        txtIdioma.setText("");
        txtSector.setText("");
        txtServicio.setText("");
        txtTarifa.setText("");
        txtNombre.requestFocus();
    }

    private void salir() {
        int resp = JOptionPane.showConfirmDialog(this, "¿Deseas salir de la aplicación?", "Confirmar salida", JOptionPane.YES_NO_OPTION);
        if (resp == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Main ventana = new Main();
            ventana.setVisible(true);
        });
    }

    public class Proveedor {
    }
}