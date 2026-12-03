
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Reproductor reproductor = new Reproductor();

        // Lista de contenidos multimedia
        ArrayList<Reproducible> contenidos = new ArrayList<>();

        // Agregamos diferentes tipos de objetos
        contenidos.add(new Cancion("Bohemian Rhapsody", "Queen"));
        contenidos.add(new Video("Documental del espacio", "1080p"));
        contenidos.add(new Podcast("Charlas de Tecnologia", "Episodio 15"));

        // Recorremos la lista de manera polimorfica
        for (Reproducible item : contenidos) {
            reproductor.iniciarReproduccion(item);
        }
    }
}
