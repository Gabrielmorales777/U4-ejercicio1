
public class Podcast extends Reproducible {

    private String programa;
    private String episodio;

    public Podcast(String programa, String episodio) {
        this.programa = programa;
        this.episodio = episodio;
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo podcast: " + programa);
        System.out.println("Episodio: " + episodio);
        System.out.println("Sonido: reproduciendo transmision de audio...");
    }
}
