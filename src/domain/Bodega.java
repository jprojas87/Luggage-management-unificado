package domain;

import datastructures.list.List;

/**
 * La clase {@code Bodega} representa un almacenamiento de equipajes
 * asociado a un destino, utilizando una lista enlazada para su gestión.
 * Posee métodos que permiten agregar, acceder y remover a datos dentro de la lista
 */
public class Bodega {

    /**
     * Lista que contiene los equipajes.
     */
    private final List<Equipaje> lista = new List<>();

    /**
     * Destino asociado a la bodega.
     */
    private final String destino;

    /**
     * Construye una nueva {@code Bodega} para un destino específico.
     * @param destino ciudad destino asociada a la bodega
     */
    public Bodega(String destino) {
        this.destino = destino;
    }

    /**
     * Agrega el equipaje en la última posición de la lista
     * @param maleta equipaje que se va a almacenar
     */
    public void agregarEquipaje(Equipaje maleta) {
        lista.addLast(maleta);
    }

    /**
     * Remueve el equipaje ubicado en la última posición de la lista
     * @return equipaje extraído.
     */
    public Equipaje sacarUltimoEquipaje() {
        return lista.removeLast();
    }

    /**
     * Devuelve el destino asociado como cadena de texto
     * @return el destino como String
     */
    public String getDestino() {
        return destino;
    }

    /**
     * Verifica si la lista está vacía
     * @return {@code True} Si no hay ningún dato guardado en la lista
     *         {@code False} Si hay al menos un dato guardado en la lista
     */
    public boolean estaVacia() {
        return lista.isEmpty();
    }

    /**
     * Devuelve la cantidad de datos guardados en la lista
     * @return número de datos guardados en la lista
     */
    public int size() {
        return lista.size();
    }

    /**
     * Representación de tipo cadena de texto de la bodega
     * @return cadena de texto con los equipajes almacenados
     */
    @Override
    public String toString() {
        return lista.toString();
    }
}
