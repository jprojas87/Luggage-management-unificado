package services;

import datastructures.list.List;
import domain.Bodega;
import domain.BodegaAvion;
import domain.ColaGeneral;
import domain.Equipaje;
import util.Constantes;
import util.LuggageJsonReader;
import util.Validacion;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

/**
 * La clase {@code InterfazGestorEquipaje} representa la capa de interacción
 * con el usuario para gestionar el flujo de equipajes en el sistema.
 * <p>
 * Se encarga de registrar equipajes manualmente o desde archivos JSON,
 * procesarlos hacia bodegas intermedias, asignarlos a vuelos, y finalmente
 * desembarcarlos en el destino correspondiente. Además, permite mostrar
 * estadísticas y listas de pasajeros.
 * </p>
 */
public class InterfazGestorEquipaje {

    private final ColaGeneral colaGeneral;
    private final Scanner scanner;
    private final Bodega[] bodegas;
    private final BodegaAvion[] bodegasAvion;

    /**
     * Crea una nueva instancia de la interfaz de gestión de equipaje.
     * @param sc {@link Scanner} se usa para recibir los inputs del usuario.
     */
    public InterfazGestorEquipaje(Scanner sc) {
        this.colaGeneral = new ColaGeneral();
        this.scanner = sc;
        this.bodegas = ColeccionBodegas.obtenerBodegasDeEntrada();
        this.bodegasAvion = ColeccionBodegas.obtenerBodegasDeAviones();
    }

    /**
     * Solicita al usuario la información necesaria para crear un nuevo
     * objeto {@link Equipaje}. Incluye nombre del pasajero, destino,
     * categoría de tiquete y peso del equipaje.
     * @return un objeto {@link Equipaje} si los datos son válidos,
     *         o {@code null} si alguno de los datos es inválido.
     */
    public Equipaje obtenerEquipaje() {
        System.out.print("Nombre del pasajero: ");
        String nombrePasajero = scanner.nextLine();

        System.out.print("Destino (Bogotá, Medellín, Cali, Bucaramanga o Barranquilla): ");
        String destino = scanner.nextLine();

        boolean destinoValido = false;
        for (String d : Constantes.DESTINOS) {
            if (d.equals(destino)) {
                destinoValido = true;
                break;
            }
        }

        if (!destinoValido) {
            System.out.println("Destino inválido.");
            System.out.println("Verifica que esté escrito exactamente igual a los destinos dados o que sea correcto.");
            return null;
        }

        System.out.print("Tiquete (L, M, S): ");
        String categoriaTiquete = scanner.nextLine().trim().toUpperCase();

        boolean categoriaValida = Validacion.esCategoriaValida(categoriaTiquete);
        if (!categoriaValida) {
            System.out.println("Categoría de tiquete inválida.");
            return null;
        }

        System.out.print("Ingresa el peso del equipaje (sin puntos ni comas): ");
        int peso;
        try {
            peso = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Peso inválido");
            return null;
        }

        return new Equipaje(nombrePasajero, destino, categoriaTiquete, peso);
    }

    /**
     * Registra un equipaje en la cola general tras solicitar los datos
     * al usuario mediante {@link #obtenerEquipaje()}.
     * <p>
     * Si la información ingresada no es válida, el registro no se completa.
     * </p>
     */
    public void registrarEquipaje() {
        Equipaje equipaje = obtenerEquipaje();

        if (equipaje == null) {
            System.out.println("No se pudo registrar el equipaje.");
            return;
        }

        colaGeneral.registrarEquipaje(equipaje);
        System.out.println("El equipaje se registró con éxito.");
    }

    /**
     * Registra múltiples equipajes cargándolos desde un archivo JSON.
     * <p>
     * Los archivos válidos son:
     * <ul>
     *   <li>{@code luggage_500.json}</li>
     *   <li>{@code luggage_700.json}</li>
     *   <li>{@code luggage_1000.json}</li>
     * </ul>
     * </p>
     */
    public void registrarMultiplesEquipajes() {
        System.out.print("Elige la cantidad de equipajes a registrar (300, 500, 700, 1000): ");
        String opcion = scanner.nextLine().trim();

        String rutaArchivo = "./src/resources/luggage_" + opcion + ".json";
        Path archivo = Path.of(rutaArchivo);

        if (!Files.exists(archivo)) {
            System.out.printf("El archivo %s no existe. Intenta con 300, 500, 700 o 1000.%n", rutaArchivo);
            return;
        }

        var lector = new LuggageJsonReader(rutaArchivo);
        java.util.List<Equipaje> equipajes = lector.cargarDatos();

        int cantidadAntes = colaGeneral.size();

        for (Equipaje l : equipajes) {
            colaGeneral.registrarEquipaje(l);
        }

        int cantidadDespues = colaGeneral.size();

        System.out.println("Se registraron " + equipajes.size() + " equipajes en la cola general.");
        System.out.println("Cantidad antes: " + cantidadAntes + " | Ahora: " + cantidadDespues + "\n");
    }

    /**
     * Procesa los equipajes de la cola general y los envía a las
     * bodegas intermedias según su destino.
     * <p>
     * Si la cola está vacía, muestra un mensaje informativo.
     * </p>
     */
    public void procesarEquipajes() {
        if (colaGeneral.estaVacia()) {
            System.out.println("No hay equipajes en la cola general.");
            System.out.println("Primero debes registrar equipajes usando la opción 1 o 2 del menú.\n");
            return;
        }

        Bodegas.procesarEquipaje(colaGeneral, bodegas);
        System.out.println("Los equipajes fueron procesados y enviados a sus bodegas correctamente.");
    }

    /**
     * Simula el abordaje de los equipajes desde las bodegas de entrada
     * hacia las bodegas de los aviones, validando primero que existan
     * equipajes disponibles.
     * <p>
     * También muestra un resumen de los equipajes no abordados y
     * la cantidad de equipajes cargados por vuelo.
     * </p>
     */
    public void abordarVuelo() {
        if (!Avion.verificarEquipajesParaAbordar(bodegas)) {
            System.out.println("No hay equipajes en las bodegas para abordar el vuelo.");
            return;
        }

        List<Equipaje> noAbordados = Avion.abordarVuelo(bodegas, bodegasAvion);

        if (!Avion.verificarMinimoPorVuelo(bodegasAvion, 50)) {
            System.out.println("No se puede despegar: algún vuelo no cumple con el mínimo de 50 equipajes.");
            return;
        }

        Validacion.mostrarResumenNoAbordadas(noAbordados);

        System.out.println("\nResumen de equipajes abordados por vuelo:");
        for (BodegaAvion vuelo : bodegasAvion) {
            int totalEquipajes = vuelo.size();
            System.out.printf("✈️ Vuelo destino: %s | Equipajes abordados: %d%n",
                    vuelo.getDestino(), totalEquipajes);
        }
    }

    /**
     * Desembarca los equipajes de los vuelos, simulando que los
     * pasajeros han llegado a su destino.
     * <p>
     * Si no hay equipajes en los vuelos, muestra un mensaje con la
     * secuencia de pasos que debe seguir el usuario.
     * </p>
     */
    public void desembarcarVuelo() {
        boolean vuelosVacios = true;
        for (BodegaAvion vuelo : bodegasAvion) {
            if (!vuelo.estaVacia()) {
                vuelosVacios = false;
                break;
            }
        }

        if (vuelosVacios) {
            System.out.println("No hay equipajes en los vuelos para desembarcar.");
            System.out.println("Usa la opción 1 o 2 para registrar equipajes, luego la opción 3 para procesarlos y finalmente la opción 4 para abordar.\n");
            return;
        }

        var estadisticasFinales = Avion.desembarcarVuelo(bodegasAvion);

        int i = 0;
        for (BodegaAvion vuelo : bodegasAvion) {
            int[] stats = estadisticasFinales.get(i++);
            System.out.printf("✈️ Vuelo destino: %s | Equipajes desembarcados: %d | Peso total: %d kg%n",
                    vuelo.getDestino(), stats[0], stats[1]);
        }

        System.out.println("\n✅ Todos los vuelos han desembarcado. Los pasajeros han llegado a su destino correspondiente.\n");
    }

    /**
     * Muestra la lista de pasajeros por vuelo (pila) utilizando
     * {@link Estadisticas#mostrarListaDePasajeros(BodegaAvion[])}.
     */
    public void mostrarListaPasajeros() {
        Estadisticas.mostrarListaDePasajeros(bodegasAvion);
    }

    /**
     * Muestra estadísticas de cada vuelo, incluyendo cantidad de
     * pasajeros y peso total de equipajes, utilizando
     * {@link Estadisticas#mostrarEstadisticas(BodegaAvion[])}.
     */
    public void mostrarEstadisticas() {
        Estadisticas.mostrarEstadisticas(bodegasAvion);
    }
}
