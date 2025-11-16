package es.tiernoparla.alvaro;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        Tarea analisis = new Tarea("Análisis", 3000);
        Tarea diseno = new Tarea("Diseño", 2000);
        Tarea codificacion = new Tarea("Codificación", 1000);
        Tarea pruebas = new Tarea("Pruebas", 2000);

        // Análisis y Diseño pueden lanzarse, pero Diseño depende de Análisis
        System.out.println("Lanzando Análisis...");
        analisis.start();

        // Diseño no puede empezar hasta que acabe Análisis
        analisis.join();
        System.out.println("Lanzando Diseño...");
        diseno.start();

        // Codificación depende de Análisis + Diseño
        diseno.join();
        System.out.println("Lanzando Codificación...");
        codificacion.start();

        // Pruebas depende de Diseño (que ya ha terminado aquí)
        System.out.println("Lanzando Pruebas...");
        pruebas.start();
    }
}
