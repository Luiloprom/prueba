package es.etg.dam.psp;

public class Taller {
    private final String MSG_EXPONER = "El Sastre %s a expuesto el traje %d";
    private final String MSG_VENDER = "El Distribuidor %s ha vendido el traje %d";

    private final int MIN_TRAJES = 0;
    private final int MAX_TRAJES = 1;

    private int numTrajes = 0;

    public synchronized void exponer(String nombre, int numTraje) throws InterruptedException {
        while (numTrajes == MAX_TRAJES) {
            wait();
        }
        numTrajes++;
        System.out.println(String.format(MSG_EXPONER, nombre, numTraje));
        notify();
    }

    public synchronized void vender(String nombre, int numTraje) throws InterruptedException {
        while (numTrajes == MIN_TRAJES) {
            wait();
        }
        numTrajes--;
        System.out.println(String.format(MSG_VENDER, nombre, numTraje));
        notify();
    }

}
