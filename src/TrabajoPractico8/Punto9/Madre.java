package TrabajoPractico8.Punto9;

public class Madre implements Runnable {
    private Mesa mesa;

    public Madre(Mesa m) {
        this.mesa = m;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < 5; i++) {
                mesa.atender();
                mesa.entregar();
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

}
