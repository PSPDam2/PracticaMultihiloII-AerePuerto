package Ejercicio;

public class Pista {

    private boolean ocupada = false;
    private int avionesEsperando = 0;

    public synchronized void entrarPista(boolean esAvion) {
        if (esAvion) {
            avionesEsperando++;
        }

        // condicion de espera
        while (ocupada || (!esAvion && avionesEsperando > 0)) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // ya puedo entrar
        ocupada = true;
        if (esAvion) {
            avionesEsperando--;
        }
    }

    /** el aeroplano ha despegado y la pista queda libre para el siguiente */
    public synchronized void salirPista() {
        ocupada = false;
        notifyAll(); // avisamos a los que están esperando
    }
}

