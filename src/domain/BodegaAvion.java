package domain;

import datastructures.stack.Stack;
import services.InventarioEquipaje;

/**
 * La clase {@code BodegaAvion} representa el almacenamiento de equipajes
 * en un avión con destino específico.
 * <p>
 * Los equipajes se organizan en una pila, lo que significa
 * que siguen el orden LIFO (Last In, First Out). Además, mantiene un
 * inventario mediante la clase {@link InventarioEquipaje}, que controla
 * los cupos disponibles según la categoría del tiquete.
 * </p>
 */
public class BodegaAvion {

    /**
     * Pila que contiene los objetos {@code Equipaje}.
     * Se usa para gestionar la entrada y salida en orden LIFO.
     */
    private final Stack<Equipaje> pila = new Stack<>();

    /**
     * Destino del avión asociado a la pila
     */
    private final String destino;

    /**
     * Inventario que permite controlar las cantidades de equipajes por
     * categoría (L, M, S) y los límites máximos permitidos.
     */
    private final InventarioEquipaje inventario = new InventarioEquipaje();


    /**
     * Construye una nueva {@code BodegaAvion} asociada a un destino específico.
     * @param destino Lugar destino a donde se dirige el avíon
     */
    public BodegaAvion(String destino) {
        this.destino = destino;
    }

    /**
     * Devuelve una representación de tipo cadena de texto del destino asociado a la pila
     * @return Cadena de texto con el estino asociado al avíon
     */
    public String getDestino() {
        return destino;
    }

    /**
     * Obtiene todos los equipajes almacenados en la pila.
     * @return un iterable con los equipajes de la pila
     */
    public Iterable<Equipaje> getPasajeros() {
        return pila;
    }

    /**
     * Intenta agregar un equipaje a la pila, verificando
     * que exista cupo en el inventario para la categoría.
     * @param maleta equipaje que se quiere agregar
     * @return {@code true} si fue agregado exitosamente,
     *         {@code false} si no hay más cupo.
     */
    public boolean agregarEquipaje(Equipaje maleta) {
        String categoriaTiquete = maleta.categoriaTiquete();

        if (inventario.hayCupoPara(categoriaTiquete)) {
            pila.push(maleta);
            inventario.incrementarContadores(maleta.categoriaTiquete());
            return true;
        }
        return false;
    }

    /**
     * Elimina el equipaje que está en el tope de la pila
     * @return el equipaje guardado en la variable maleta
     */
    public Equipaje sacarTope() {
        Equipaje maleta = pila.pop();
        inventario.decrementarContadores(maleta.categoriaTiquete());
        return maleta;
    }

    /**
     * Verifica si la pila está vacía
     * @return {@code true} si la pila no tiene nada guardado
     *         {@code false} si hay al menos un dato guardado en la pila
     */
    public boolean estaVacia() {
        return pila.isEmpty();
    }

    /**
     * Devuelve la cantidad de equipajes almacenados en la pila
     * @return número de equipajes guardados en la pila
     */
    public int size() {
        return pila.size();
    }

    /**
     * Representación en cadena de texto de los elementos guardados en la pila
     * @return cadena de texto con los equipajes de la pila
     */
    @Override
    public String toString() {
        return pila.toString();
    }
}
