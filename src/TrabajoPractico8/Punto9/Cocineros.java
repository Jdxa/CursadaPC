package TrabajoPractico8.Punto9;

public class Cocineros implements Runnable {
    private Mesa mesa;
    private int tipo;

    public Cocineros(Mesa m, int t) {
        this.mesa = m;
        this.tipo = t;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < 5; i++) {
                switch (tipo) {
                    case 0:
                        mesa.preparar();
                        break;
                    case 1:
                        mesa.cocinar();
                        break;
                    case 2:
                        mesa.cortar(tipo);
                        break;
                    case 3:
                        mesa.cortar(tipo);

                        break;
                    default:
                        break;
                }
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
