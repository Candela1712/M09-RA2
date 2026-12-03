import java.util.Random;
public class Soci extends Thread {
    private Compte compte;
    private float aportacio = 10f;
    private int esperaMax = 100;
    private Random rnd;
    private int maxAnys = 10;

    public Soci() {
        this.compte = Compte.getInstance();
        this.rnd = new Random();
    }

    public Compte getCompte() {
        return compte;
    }

    @Override 
    public void run() {
        int totalMesos = maxAnys * 12;

        for (int mes = 0; mes < totalMesos; mes++) {
            if (mes % 2 == 0) {
                compte.ingressar(aportacio);
            } else {
                compte.retirar(aportacio);
            }

            try {
                Thread.sleep(rnd.nextInt(esperaMax));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
