package Ejercicio;

public class Aeroplano extends Thread {

    private boolean esAvion;
    private Pista pista;

    public Aeroplano(boolean esAvion, Pista pista) {
        this.esAvion = esAvion;
        this.pista = pista;
    }

    private String getTipo() {
        if (esAvion) {
            return "AVION";
        } else {
            return "AVIONETA";
        }
    }

    @Override
    public void run() {
        System.out.println("Llega a pista el/la " + getTipo() + " con número " + getName());

        // pide la pista
        pista.entrarPista(esAvion);
        System.out.println("Aeroplano de tipo: " + getTipo() + " con número " + getName() + " entra en la pista de despegue...");

        // tiempo de despegue + turbulencias
        try {
            if (esAvion) {
                Thread.sleep(3000);
            } else {
                Thread.sleep(2000);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Aeroplano de tipo: " + getTipo() + " con número " + getName() + " ha despegado.");
        pista.salirPista();
    }
}