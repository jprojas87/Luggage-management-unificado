package services;

import datastructures.list.List;
import domain.Equipaje;

/**
 * La clase {@code QuickLuggageSorting} implementa el algoritmo de ordenamiento rápido (QuickSort)
 * adaptado para ordenar objetos de tipo {@link Equipaje} en función de la prioridad de su
 * categoría de tiquete.
 * <p>
 * Las categorías se clasifican con la siguiente prioridad:
 * <ul>
 *   <li>"L" → 3 (alta prioridad)</li>
 *   <li>"M" → 2 (prioridad media)</li>
 *   <li>"S" → 1 (prioridad baja)</li>
 *   <li>Otros valores → 0 (sin prioridad)</li>
 * </ul>
 * <p>
 * El algoritmo organiza la lista de menor a mayor según la prioridad asignada.
 */
public class QuickLuggageSorting {

    /**
     * Asigna un valor numérico de prioridad a un equipaje en función de la
     * categoría de su tiquete.
     * @param maleta Objeto de tipo {@link Equipaje} del cual se obtiene la categoría de tiquete.
     * @return Un número entero que representa la prioridad:
     *         3 si la categoría es "L", 2 si es "M", 1 si es "S", 0 en cualquier otro caso
     */
    private static int prioridad(Equipaje maleta) {
        String categoriaTiquete = maleta.categoriaTiquete();
        return switch (categoriaTiquete) {
            case "L" -> 3;
            case "M" -> 2;
            case "S" -> 1;
            default -> 0;
        };
    }

    /*
     * Método público para ordenar una lista de equipajes usando QuickSort.
     * El usuario solo pasa la lista; los índices se manejan internamente.
     */

    /**
     * Ordena una lista de objetos {@link Equipaje} utilizando el algoritmo QuickSort.
     * <p>
     *     El ordenamiento se basa en la prioridad de la categoría de tiquete, de menor a mayor.
     * </p>
     * @param lista Lista de objetos {@link Equipaje} a ordenar.
     *     Si la lista es {@code null} o está vacía, no se realiza ninguna operación.
     */
    public static void quickSort(List<Equipaje> lista) {
        if (lista == null || lista.isEmpty()) return;
        quickSort(lista, 0, lista.size() - 1);
    }

    /**
     * Implementación recursiva del algoritmo QuickSort que ordena una sublista
     * de {@link Equipaje} dentro de los índices especificados.
     * @param lista Lista de objetos {@link Equipaje} a ordenar.
     * @param inicio Índice inicial de la sublista a ordenar.
     * @param fin Índice final de la sublista a ordenar.
     */
    private static void quickSort(List<Equipaje> lista, int inicio, int fin) {
        if (inicio < fin) {
            Equipaje pivote = lista.get(fin);
            int i = inicio - 1;

            for (int j = inicio; j < fin; j++) {
                int prioridadJ = prioridad(lista.get(j));
                int prioridadPivote = prioridad(pivote);

                if (prioridadJ <= prioridadPivote) {
                    i++;
                    Equipaje temp = lista.get(i);
                    lista.set(i, lista.get(j));
                    lista.set(j, temp);
                }
            }

            Equipaje temp = lista.get(i + 1);
            lista.set(i + 1, lista.get(fin));
            lista.set(fin, temp);

            int indiceParticion = i + 1;

            quickSort(lista, inicio, indiceParticion - 1);
            quickSort(lista, indiceParticion + 1, fin);
        }
    }
}
