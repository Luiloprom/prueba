package es.etg.dam.psp;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class Sastre implements Runnable {
    private final String MSG_ERROR = "El sastre %s no a podido vender el traje %d";

    private Taller taller;
    private String nombre;
    private int numTrajes;

    @Override
    public void run() {
        for (int i = 1; i <= numTrajes; i++) {
            try {
                taller.exponer(nombre, i);
            } catch (InterruptedException e) {
                System.out.println(String.format(MSG_ERROR, nombre, i));
            }
        }
    }
}
