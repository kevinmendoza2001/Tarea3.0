/// kevin mendoza
public class Libro {
    String titulo;
    String auto;
    int anioPublicacion;

    public Libro(String titulo, String auto, int anioPublicacion) {
        this.titulo = titulo;
        this.auto = auto;
        this.anioPublicacion = anioPublicacion;
    }

    void imprimirInfo(){
        System.out.println("INFORMACION DEL LIBRO");
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + auto);
        System.out.println("Año de publicación: " + anioPublicacion);
    }
}