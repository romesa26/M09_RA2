import java.util.Random;

public class Filosof extends Thread {

    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana;
    private Random random;

    public Filosof(String nom) {
        super(nom);
        gana = 0;
        random = new Random();
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    private void espera(int min, int max) {
        try {
            Thread.sleep(min + random.nextInt(max - min + 1));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void menjar() {
        while (true) {
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra " + forquillaEsquerra.getNumero());
                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);
                    System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta " + forquillaDreta.getNumero());
                    System.out.println("Filòsof: " + getName() + " menja");
                    espera(1000, 2000);
                    forquillaDreta.setEnUs(false);
                    forquillaEsquerra.setEnUs(false);
                    gana = 0;
                    System.out.println("Filòsof: " + getName() + " ha acabat de menjar");
                    return;
                }
                forquillaEsquerra.setEnUs(false);
                System.out.println("Filòsof: " + getName() + " deixa l'esquerra(" + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
            }
            espera(500, 1000);
            gana++;
            System.out.println("Filòsof: " + getName() + " gana=" + gana);
        }
    }

    public void pensar() {
        System.out.println("Filòsof: " + getName() + " pensant");
        espera(1000, 2000);
    }

    @Override
    public void run() {
        while (true) {
            menjar();
            pensar();
        }
    }
}