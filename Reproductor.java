
public class Reproductor {

    public void iniciarReproduccion(Reproducible item) {

        System.out.println("\n--- INICIANDO REPRODUCCION ---");

        item.reproducir();

        System.out.println("-----------------------------");
    }
}
