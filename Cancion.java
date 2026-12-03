
public class Cancion extends Reproducible {

    private String titulo;
    private String artista;

    public Cancion(String titulo, String artista) {
        this.titulo = titulo;
        this.artista = artista;
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo cancion: " + titulo);
        System.out.println("Artista: " + artista);
        System.out.println("Sonido: reproduciendo audio...");
    }
}
