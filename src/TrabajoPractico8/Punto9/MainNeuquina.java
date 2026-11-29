package TrabajoPractico8.Punto9;

public class MainNeuquina {
    public static void main(String[] args) {
        Mesa mesa = new Mesa();

        new Thread(new Madre(mesa), "madre").start();
        new Thread(new Cocineros(mesa, 0), "padre").start();
        new Thread(new Cocineros(mesa, 1), "hermano mayor").start();
        new Thread(new Cocineros(mesa, 2), "hermano medio").start();
        new Thread(new Cocineros(mesa, 3), "hermano menor").start();

        for (int i = 0; i < 5; i++) {
            new Thread(new Cliente(mesa), "cliente-" + (i + 1)).start();
        }
    }
}
