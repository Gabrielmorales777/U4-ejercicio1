
public class Video extends Reproducible {

    private String titulo;
    private String calidad;

    public Video(String titulo, String calidad) {
        this.titulo = titulo;
        this.calidad = calidad;
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo video: " + titulo);
        System.out.println("Calidad: " + calidad);
        System.out.println("Visualizacion: mostrando imagen y sonido...");
    }
}
