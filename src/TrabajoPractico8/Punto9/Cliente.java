package TrabajoPractico8.Punto9;

public class Cliente implements Runnable {
    private Mesa mesa;

    public Cliente(Mesa m) {
        this.mesa = m;
    }

    @Override
    public void run() {
        try {
            mesa.ingresar();
            mesa.salir();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
