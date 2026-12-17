import java.util.Random;

public class Filosof extends Thread {

    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana;
    private int numComensal;
    private Random random;

    public Filosof(int numComensal) {
        super("Fil" + numComensal);
        this.numComensal = numComensal;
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

    public int getNumComensal() {
        return numComensal;
    }

    private void espera(int min, int max) {
        try {
            Thread.sleep(min + random.nextInt(max - min + 1));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void agafarForquillaEsquerra() {
        synchronized (forquillaEsquerra) {
            while (forquillaEsquerra.getPropietari() != Forquilla.LLIURE) {
                System.out.println(getName() + " espera forquilla esq en mans de:" + forquillaEsquerra.getPropietari());
                try {
                    forquillaEsquerra.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            forquillaEsquerra.setPropietari(numComensal);
        }
    }

    public boolean agafarForquillaDreta() {
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() == Forquilla.LLIURE) {
                forquillaDreta.setPropietari(numComensal);
                return true;
            }
            return false;
        }
    }

    private void deixarForquilla(Forquilla forquilla) {
        synchronized (forquilla) {
            forquilla.setPropietari(Forquilla.LLIURE);
            forquilla.notifyAll();
        }
    }

    public void agafarForquilles() {
        while (true) {
            System.out.println(getName() + " intenta agafar forquilla esquerra");
            agafarForquillaEsquerra();
            if (agafarForquillaDreta()) {
                System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNumero()
                        + ") dreta(" + forquillaDreta.getNumero() + ") i gana:" + gana);
                return;
            }
            deixarForquilla(forquillaEsquerra);
            gana++;
            espera(500, 1000);
        }
    }

    public void dixarForquilles() {
        deixarForquilla(forquillaDreta);
        deixarForquilla(forquillaEsquerra);
    }

    public void menjar() {
        System.out.println(getName() + " menja");
        espera(1000, 2000);
        dixarForquilles();
        gana = 0;
        System.out.println(getName() + " ha acabat de menjar");
    }

    public void pensar() {
        System.out.println(getName() + " pensant");
        espera(1000, 2000);
    }

    @Override
    public void run() {
        while (true) {
            agafarForquilles();
            menjar();
            pensar();
        }
    }
}