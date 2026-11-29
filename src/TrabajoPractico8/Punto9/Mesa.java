package TrabajoPractico8.Punto9;

import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.Condition;

public class Mesa {
    private int tomates = 0;
    private int queso = 0;

    private int enFila = 0;
    private Lock cerrojo = new ReentrantLock();
    private Condition[] conCocina;
    private boolean[] puede;
    private Condition conAtender = cerrojo.newCondition();
    private Condition conFila = cerrojo.newCondition();
    private Condition conEntrega = cerrojo.newCondition();
    private boolean entregada = false;
    private boolean hecha = false;

    public Mesa() {
        this.conCocina = new Condition[4];
        this.puede = new boolean[4];
        for (int i = 0; i < conCocina.length; i++) {
            this.conCocina[i] = cerrojo.newCondition();
        }
        for (int i = 0; i < puede.length; i++) {
            this.puede[i] = false;
        }
    }

    public void ingresar() throws InterruptedException {
        cerrojo.lock();
        try {
            enFila++;
            conAtender.signal();
            System.out.println(Thread.currentThread().getName() + " se pone en la fila");

        } finally {
            cerrojo.unlock();
        }
    }

    public void salir() throws InterruptedException {
        cerrojo.lock();
        try {
            while (!entregada) {
                conFila.await();
            }
            enFila--;
            entregada = false;
            System.out.println(Thread.currentThread().getName() + " recibio una pizza");
        } finally {
            cerrojo.unlock();
        }
    }

    public void atender() throws InterruptedException {
        cerrojo.lock();
        try {
            while (enFila == 0) {
                conAtender.await();
            }
            System.out.println(Thread.currentThread().getName() + " atiende");
            // 0 es padre, 1 es mayor, 2 es medio, 3 es menor
            puede[2] = true;
            puede[3] = true;
            conCocina[2].signal();
            conCocina[3].signal();

        } finally {
            cerrojo.unlock();
        }
    }

    public void cortar(int i) throws InterruptedException {
        cerrojo.lock();
        try {

            while (!puede[i]) {
                conCocina[i].await();
            }
            if (i == 2) {
                // corta queso
                this.queso = this.queso + 8;
                System.out.println(Thread.currentThread().getName() + " corto queso. Queso: " + queso);
            } else if (i == 3) {
                // corta tomate
                this.tomates = this.tomates + 2;
                System.out.println(Thread.currentThread().getName() + " corto tomate. Tomate: " + tomates);
            }
            conCocina[0].signal(); // aviso al padre para que prepare
            puede[i] = false;

        } finally {
            cerrojo.unlock();
        }
    }

    public void preparar() throws InterruptedException {
        cerrojo.lock();
        try {
            while (tomates < 2 || queso < 8) {
                conCocina[0].await();
            }
            System.out.println(Thread.currentThread().getName() + " preparo una pizza");
            this.tomates = this.tomates - 2;
            this.queso = this.queso - 8;
            // System.out.println("Queso: " + queso + " .Tomate: " + tomates);
            puede[1] = true;
            conCocina[1].signal();
        } finally {
            cerrojo.unlock();
        }
    }

    public void cocinar() throws InterruptedException {
        cerrojo.lock();
        try {
            // el m
            while (!puede[1]) {
                conCocina[1].await();
            }
            System.out.println(Thread.currentThread().getName() + " cocina la pizza");
            hecha = true;
            conEntrega.signal();
            puede[1] = false;
        } finally {
            cerrojo.unlock();
        }
    }

    public void entregar() throws InterruptedException {
        cerrojo.lock();
        try {
            while (!hecha) {
                conEntrega.await();
            }
            System.out.println(Thread.currentThread().getName() + " entrega la pizza");
            hecha = false;
            entregada = true;
            conFila.signal();
        } finally {
            cerrojo.unlock();
        }
    }

}