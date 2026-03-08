import java.util.Scanner;

class SistemaReproduccion {
    private ColaReproduccion colaReproduccion;
    private HistorialReproduccion historialReproduccion;
    private Cancion cancionActual;
    private boolean modoAleatorio;
    private boolean modoRepeticion;
    private Scanner scanner = new Scanner(System.in);

    public SistemaReproduccion() {
        colaReproduccion = new ColaReproduccion();
        historialReproduccion = new HistorialReproduccion();
        cancionActual = null;
        modoAleatorio = false;
        modoRepeticion = false;
    }

    public Cancion getCancionActual() {
        return cancionActual;
    }

    public void reproducirSiguiente() {
        if (modoRepeticion && cancionActual != null) {
            System.out.println("Reproduciendo de nuevo: " + cancionActual);
            return;
        }

        if (colaReproduccion.estaVacia()) {
            System.out.println("No hay más canciones en la cola.");
            cancionActual = null;
            return;
        }

        cancionActual = colaReproduccion.desencolar();
        historialReproduccion.agregar(cancionActual);
        System.out.println("Reproduciendo: " + cancionActual);
    }

    public void reproducirAnterior() {
        NodoReproduccion actual = historialReproduccion.obtenerUltimoNodo();

        if (actual == null || actual.anterior == null) {
            System.out.println("No hay canción anterior en el historial.");
        } else {
            cancionActual = actual.anterior.cancion;
            System.out.println("Reproduciendo anterior: " + cancionActual);
        }
    }

    public void verCola() {
        System.out.println("Cola de reproducción:");
        colaReproduccion.mostrar();
    }

    public void verHistorial() {
        System.out.println("Historial de reproducción:");
        historialReproduccion.mostrar();
    }

    public void activarAleatorio() {
        modoAleatorio = !modoAleatorio;
        System.out.println("Modo aleatorio " + (modoAleatorio ? "activado" : "desactivado"));
    }

    public void activarRepetir() {
        modoRepeticion = !modoRepeticion;
        System.out.println("Modo repetición " + (modoRepeticion ? "activado" : "desactivado"));
    }
    
    public void menu() {
        int opcion;
        do {
            System.out.println("\n=== MENÚ REPRODUCCIÓN ===");
            System.out.println("1. Ver canción actual");
            System.out.println("2. Reproducir siguiente");
            System.out.println("3. Reproducir anterior");
            System.out.println("4. Ver cola de reproducción");
            System.out.println("5. Ver historial de reproducción");
            System.out.println("6. Activar/desactivar aleatorio");
            System.out.println("7. Activar/desactivar repetición");
            System.out.println("8. Volver al menú principal");

            opcion = scanner.nextInt();
            switch (opcion) {

                case 1:
                    if (cancionActual != null)
                        System.out.println("Canción actual: " + cancionActual);
                    else
                        System.out.println("No hay canción en reproducción.");
                    break;

                case 2:
                    reproducirSiguiente();
                    break;

                case 3:
                    reproducirAnterior();
                    break;

                case 4:
                    verCola();
                    break;

                case 5:
                    verHistorial();
                    break;

                case 6:
                    activarAleatorio();
                    break;

                case 7:
                    activarRepetir();
                    break;

                case 8:
                    System.out.println("Volviendo al menu principal...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 8);
    }
}
