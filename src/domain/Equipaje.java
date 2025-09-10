package domain;

/**
 * La clase {@code Equipaje} representa un registro inmutable de la información
 * asociada a un equipaje en un aeropuerto o sistema de transporte.
 * <p>
 * Se implementa como un {@link java.lang.Record}, por lo que es inmutable y
 * provee automáticamente métodos como {@code equals}, {@code hashCode} y {@code toString}.
 * </p>
 * @param pasajero Nombre del pasajero al que pertenece el equipaje
 * @param destino Nombre de la ciudad a la que va dirigido el pasajero dueño del equipaje
 * @param categoriaTiquete Categoría que clasifica le prioridad del pasajero
 * @param peso Peso en Kg del equipaje como tal
 */
public record Equipaje(String pasajero, String destino, String categoriaTiquete, int peso) {
}
