import java.util.Scanner;

class Biblioteca {
    ListaCanciones canciones;
    ListaCanciones favoritas;
    ListaPlaylist playlist;
    ColaReproduccion colaReproduccion;
    private Scanner scanner = new Scanner(System.in);

    public Biblioteca() {
        this.canciones = new ListaCanciones();
        this.favoritas = new ListaCanciones();
        this.playlist = new ListaPlaylist();
        this.colaReproduccion = new ColaReproduccion();
        cargarCanciones();
    }

    public void cargarCanciones() {
        canciones.agregarCancion(new Cancion("505", "Arctic Monkeys", 413));
        canciones.agregarCancion(new Cancion("Whyd You Only Call Me When Youre High?", "Arctic Monkeys", 241));
        canciones.agregarCancion(new Cancion("I Wanna Be Yours", "Arctic Monkeys", 303));
        canciones.agregarCancion(new Cancion("Stop the World I Wanna Get Off With You", "Arctic Monkeys", 311));
        canciones.agregarCancion(new Cancion("Fireside", "Arctic Monkeys", 301));
        canciones.agregarCancion(new Cancion("R U Mine?", "Arctic Monkeys", 321));
        canciones.agregarCancion(new Cancion("Do I Wanna Know?", "Arctic Monkeys", 432));
        canciones.agregarCancion(new Cancion("Snap Out Of It", "Arctic Monkeys", 313));
        canciones.agregarCancion(new Cancion("Knee Socks", "Arctic Monkeys", 417));
        canciones.agregarCancion(new Cancion("Arabella", "Arctic Monkeys", 327));
        canciones.agregarCancion(new Cancion("Sex, Drugs, Etc", "Beach Weather", 316));
        canciones.agregarCancion(new Cancion("Chit Chat", "Beach Weather", 320));
        canciones.agregarCancion(new Cancion("Unlovable", "Beach Weather", 330));
        canciones.agregarCancion(new Cancion("Swoon", "Beach Weather", 341));
        canciones.agregarCancion(new Cancion("The Beach", "The Neighbourhood", 415));
        canciones.agregarCancion(new Cancion("White Mustang", "Lana Del Rey", 244));
        canciones.agregarCancion(new Cancion("Video Games", "Lana Del Rey", 441));
        canciones.agregarCancion(new Cancion("Summertime Sadness", "Lana Del Rey", 425));
        canciones.agregarCancion(new Cancion("Diet Mountain Draw", "Lana Del Rey", 342));
        canciones.agregarCancion(new Cancion("West Coast", "Lana Del Rey", 416));
    }

    public void mostrarCanciones() {
        System.out.println("Canciones en la biblioteca:");
        canciones.mostrar();
    }

    public void agregarFavorito(Cancion cancion) {
        if (!favoritas.contiene(cancion)) {
            favoritas.agregarCancion(cancion);
            System.out.println("Añadido a favoritos: " + cancion);
        } else {
            System.out.println("La canción ya está en favoritos.");
        }
    }

    public void verFavoritos() {
        System.out.println("Canciones favoritas:");
        favoritas.mostrar();
    }

    public void eliminarFavorito(Cancion cancion) {
        if (favoritas.contiene(cancion)) {
            favoritas.eliminarCancion(cancion);
            System.out.println("Eliminado de favoritos: " + cancion);
        } else {
            System.out.println("La canción no está en favoritos.");
        }
    }

    public void crearPlaylist(String nombre) {
        playlist.agregarPlaylist(new Playlist(nombre));
        System.out.println("Playlist \"" + nombre + "\" creada con éxito.");
    }

    public void verPlaylists() {
        System.out.println("Playlists disponibles:");
        playlist.mostrar();
    }

    public void agregarCancionAPlaylist(Playlist playlist, Cancion cancion) {
        playlist.agregarCancion(cancion);
        System.out.println("Añadida a la playlist \"" + playlist.getNombre() + "\": " + cancion);
    }

    public void eliminarCancionDePlaylist(Playlist playlist, Cancion cancion) {
        playlist.eliminarCancion(cancion);
        System.out.println("Eliminada de la playlist \"" + playlist.getNombre() + "\": " + cancion);
    }

    public void verCancionesDePlaylist(Playlist playlist) {
        System.out.println("Canciones en la playlist \"" + playlist.getNombre() + "\":");
        playlist.mostrarCanciones();
    }

    public void agregarCancionACola(Cancion cancion) {
        colaReproduccion.encolar(cancion);
        System.out.println("Añadida a la cola de reproducción: " + cancion);
    }
    
    public void menu() {
        int opcion;
        do {
            System.out.println("\n=== MENÚ BIBLIOTECA ===");
            System.out.println("1. Ver todas las canciones");
            System.out.println("2. Añadir canción a favoritos");
            System.out.println("3. Eliminar canción de favoritos");
            System.out.println("4. Ver canciones favoritas");
            System.out.println("5. Crear nueva playlist");
            System.out.println("6. Añadir canción a playlist");
            System.out.println("7. Eliminar canción de playlist");
            System.out.println("8. Ver playlists");
            System.out.println("9. Ver canciones de una playlist");
            System.out.println("10. Añadir canción a la cola de reproducción");
            System.out.println("11. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    mostrarCanciones();
                    break;

                case 2:
                    mostrarCanciones();
                    System.out.print("Seleccione la canción a añadir a favoritos: ");
                    int indiceFavorito = scanner.nextInt();
                    Cancion cancionFavorita = canciones.obtenerCancion(indiceFavorito - 1);
                    agregarFavorito(cancionFavorita);
                    break;

                case 3:
                    verFavoritos();
                    System.out.print("Seleccione la canción a eliminar de favoritos: ");
                    int indiceEliminar = scanner.nextInt();
                    Cancion eliminar = favoritas.obtenerCancion(indiceEliminar - 1);
                    eliminarFavorito(eliminar);
                    break;

                case 4:
                    verFavoritos();
                    break;

                case 5:
                    scanner.nextLine();
                    System.out.print("Nombre de la nueva playlist: ");
                    String nombre = scanner.nextLine();
                    crearPlaylist(nombre);
                    break;

                case 6:
                    verPlaylists();
                    System.out.print("Seleccione una playlist: ");
                    int indicePlaylist = scanner.nextInt();
                    Playlist p = playlist.obtenerPlaylist(indicePlaylist - 1);

                    mostrarCanciones();
                    System.out.print("Seleccione una canción para añadir: ");
                    int indiceCancion = scanner.nextInt();

                    Cancion c = canciones.obtenerCancion(indiceCancion - 1);
                    agregarCancionAPlaylist(p, c);
                    break;

                case 7:
                    verPlaylists();
                    System.out.print("Seleccione una playlist: ");
                    int indiceEliminarPlaylist = scanner.nextInt();

                    Playlist pEliminar = playlist.obtenerPlaylist(indiceEliminarPlaylist - 1);

                    pEliminar.mostrarCanciones();

                    System.out.print("Seleccione una canción a eliminar: ");
                    int indiceCancionEliminar = scanner.nextInt();

                    Cancion cEliminar = pEliminar.obtenerCancion(indiceCancionEliminar - 1);

                    eliminarCancionDePlaylist(pEliminar, cEliminar);
                    break;

                case 8:
                    verPlaylists();
                    break;

                case 9:
                    verPlaylists();
                    System.out.print("Seleccione una playlist: ");
                    int indiceVer = scanner.nextInt();

                    Playlist pVer = playlist.obtenerPlaylist(indiceVer - 1);
                    verCancionesDePlaylist(pVer);
                    break;

                case 10:
                    mostrarCanciones();
                    System.out.print("Seleccione una canción para añadir a la cola de reproducción: ");
                    int indiceCola = scanner.nextInt();

                    Cancion cola = canciones.obtenerCancion(indiceCola - 1);
                    agregarCancionACola(cola);
                    break;

                case 11:
                    System.out.println("Volviendo al menú principal...");
                    break;

                default:
                    System.out.println("Opción no válida");
            }

        } while (opcion != 11);
    }
}