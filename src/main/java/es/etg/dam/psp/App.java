package es.etg.dam.psp;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static final String NOM_SASTRE = "Juan";
    public static final String NOM_DISTRI = "Pepe";

    public static final String MSG_FINAL = "A terminado el programa";
    public static final int NUM_TRAJES = 15;

    public static void main(String[] args) throws Exception {

        List<Thread> hilos = new ArrayList<>();
        Taller taller = new Taller();

        Thread sastre = new Thread(new Sastre(taller, NOM_SASTRE, NUM_TRAJES));
        hilos.add(sastre);
        sastre.start();

        Thread distri = new Thread(new Distribuidor(taller, NOM_DISTRI, NUM_TRAJES));
        hilos.add(distri);
        distri.start();

        for (Thread hilo : hilos) {
            hilo.join();
        }

        System.out.println(MSG_FINAL);
    }
}
