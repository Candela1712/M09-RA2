import java.util.Random;

public class Filosof extends Thread {
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana;
    private Random rnd;

    public Filosof(String nom) {
        super(nom);
        this.gana = 0;
        this.rnd = new Random();
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void menjar() {
        boolean haMenjat = false;

        while (!haMenjat) {
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra " + forquillaEsquerra.getNumero());

                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);
                    System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta " + forquillaDreta.getNumero());

                    System.out.println("Filòsof: " + getName() + " menja");
                    dormir(1000 + rnd.nextInt(1001));

                    forquillaDreta.setEnUs(false);
                    forquillaEsquerra.setEnUs(false);
                    System.out.println("Filòsof: " + getName() + " ha acabat de menjar");
                    haMenjat = true;

                } else {
                    forquillaEsquerra.setEnUs(false);
                    System.out.println("Filòsof: " + getName() + " deixa l'esquerra(" + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
                    gana++;
                    System.out.println("Filòsof: " + getName() + " gana=" + gana);
                    dormir(500 + rnd.nextInt(501));
                }
            } else {
                gana++;
                System.out.println("Filòsof: " + getName() + " gana=" + gana);
                dormir(500 + rnd.nextInt(501));
            }
        }
    }

    public void pensar() {
        System.out.println("Filòsof: " + getName() + " pensant");
        dormir(1000 + rnd.nextInt(1001));
    }

    @Override
    public void run() {
        while (true) {
            menjar();
            pensar();
        }
    }

    private void dormir(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}