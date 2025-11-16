package es.tiernoparla.alvaro;

public class Tarea extends Thread{

    private final int tiempo;
    private final String nombre;

    public Tarea(String nombre, int tiempo){
        this.tiempo = tiempo;
        this.nombre = nombre;
    }

    @Override
    public void run(){
        try {
            Thread.sleep(tiempo);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("He acabado:"+nombre);
    }
}
