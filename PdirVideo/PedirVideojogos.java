public class PedirVideojogos {
    private String nombre;
    private String genero;
    int anosalida;
    String Creador;
    static String Videojuego = "Videojuegos";

    public PedirVideojogos() {
    }
    public PedirVideojogos(String nombre, String genero, int anosalida, String Creador) {
        this.nombre = nombre;
        this.genero = genero;
        this.anosalida = anosalida;
        this.Creador = Creador;
    }

    //Setters and Getters
    public void mostrarInfo() {
        System.out.println("El nombre del videojuego es: " + this.nombre);
        System.out.println("El género del videojuego es: " + this.genero);
        System.out.println("El año de salida del videojuego es: " + this.anosalida);
        System.out.println("El creador del videojuego es: " + this.Creador);
        System.out.println("El videojuego pertenece a la categoría: " + this.Videojuego);
    }

    
}
