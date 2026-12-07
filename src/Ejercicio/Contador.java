package Ejercicio;

public class Contador extends Thread {

    public Contador() {
        setDaemon(true);
    }

    @Override
    public void run() {
        int minuto = 0;
        while (true) {
            System.out.println(minuto);
            minuto++;
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
