package domain;

import datastructures.queue.Queue;

/**
 * La clase {@code ColaGeneral} representa una cola de objetos {@link Equipaje}.
 * <p>
 * Está basada en una estructura de datos de tipo {@link Queue}, lo que permite
 * manejar los equipajes siguiendo el orden FIFO (First In, First Out).
 * </p>
 *
 * Ofrece operaciones básicas para registrar, retirar y consultar el estado de la cola.
 */
public class ColaGeneral {

    /**
     * Cola que almacena los objetos {@code Equipaje}.
     */
    private final Queue<Equipaje> cola = new Queue<>();

    /**
     * Ingresa un dato de clase maleta a la última posición de la cola
     * @param maleta
     */
    public void registrarEquipaje(Equipaje maleta) {
        cola.enqueue(maleta);
    }

    /**
     * Aplica el método .dequeue para retirar el primer equipaje de la cola
     * @return el equipaje que fue retirado o {@code null} si la cola está vacía
     */
    public Equipaje sacarEquipaje() {
        return cola.dequeue();
    }

    /**
     * Verifica si hay objetos o no guardados en la cola
     * @return True si no hay objetos en la cola, False si hay al menos un objeto en la cola
     */
    public boolean estaVacia() {
        return cola.isEmpty();
    }

    /**
     * Cuenta cuantos objetos están guardados actualmente en la cola
     * @return Un número indicando cuantos datos hay en la cola
     */
    public int size() {
        return cola.size();
    }

    /**
     * Provee una representación de tipo {@String} de la cola
     * @return Una cadena de texto con los elementos guardados en la cola
     */
    @Override
    public String toString() {
        return cola.toString();
    }
}
