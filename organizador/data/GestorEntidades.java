package cl.llanquihuetour.organizador.data;

import cl.llanquihuetour.organizador.app.Main;
import cl.llanquihuetour.organizador.model.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GestorEntidades {

    public final List<Registrable> entidades = new ArrayList<>();

    public void agrega(Registrable entidad) {
        if (entidad != null) {
            entidades.add(entidad);
        }
    }

    public void recorrer() {
        for (Registrable entidad : entidades) {
            entidad.mostrarResumen();

            if (entidad instanceof Guias guia) {
                System.out.println("Idiomas: " + guia.getIdiomas() + " | Sector: " + guia.getSector());
            } else if (entidad instanceof Operadores operador) {
                System.out.println("Servicio: " + operador.getServicio() + " | Tarifa por persona: $" + operador.getTarifaPorPersona());
            } else if (entidad instanceof ProvAlojamiento alojamiento) {
                System.out.println("Tipo de alojamiento: " + alojamiento.getTipoAlojamiento() + " | Precio por noche: $" + alojamiento.getPrecioNoche());
            } else if (entidad instanceof ProvTransporte transporte) {
                System.out.println("Vehículo: " + transporte.getTipoDeVehiculo()
                        + " | Pasajeros: " + transporte.getCapacidadPasajeros()
                        + " | Precio por pasajero: $" + transporte.getTarifaPorPasajero());
            }

            System.out.println();
        }
    }

    public List<Registrable> getEntidades() {
        return Collections.unmodifiableList(entidades);
    }

    public Main.Proveedor[] listarProveedores() {
        return null;
    }

    public <E> void agregarColaboradores() {

    }

    public <E> void agregarProveedores(List<E> alojamiento) {

    }
}