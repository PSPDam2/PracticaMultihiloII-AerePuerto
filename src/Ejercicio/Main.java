package Ejercicio;

public class Main {

    public static void main(String[] args) {
        int numAeroplanos = 20;
        Pista pista = new Pista();

        // el contador se crea primero
        Contador contador = new Contador();
        contador.start();

        Aeroplano[] aeroplanos = new Aeroplano[numAeroplanos];

        for (int i = 0; i < numAeroplanos; i++) {
            boolean esAvion = Math.random() < 0.5; // aleatorio
            aeroplanos[i] = new Aeroplano(esAvion, pista);
            aeroplanos[i].start();

            // el siguiente llega 2 minutos después
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // esperamos a que despeguen todos
        for (int i = 0; i < numAeroplanos; i++) {
            try {
                aeroplanos[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Han despegado los 20 aeroplanos");
    }
}