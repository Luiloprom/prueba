package es.etg.dam.psp;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Distribuidor implements Runnable {
    private final String MSG_ERROR = "El distribuidor %s no a podido vender el traje %d";

    private Taller taller;
    private String nombre;
    private int numTrajes;

    @Override
    public void run() {
        for (int i = 1; i <= numTrajes; i++) {
            try {
                taller.vender(nombre, i);
            } catch (InterruptedException e) {
                System.out.println(String.format(MSG_ERROR, nombre, i));
            }
        }
    }
}
