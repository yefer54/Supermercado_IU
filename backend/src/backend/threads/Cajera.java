package backend.threads;

import backend.models.Cliente;
import backend.models.Producto;


public class Cajera extends Thread {
    private String nombre;
    private Cliente cliente;
    private long initialTime;

    public Cajera(String nombre, Cliente cliente, long initialTime) {
        this.nombre = nombre;
        this.cliente = cliente;
        this.initialTime = initialTime;
    }

    @Override
    public void run() {
        System.out.println("La cajera " + this.nombre + " COMIENZA A PROCESAR LA COMPRA DEL CLIENTE " 
                + this.cliente.getNombre() + " EN EL TIEMPO: " 
                + (System.currentTimeMillis() - this.initialTime) / 1000 + "seg");

        for (int i = 0; i < this.cliente.getCarroCompra().size(); i++) {
            Producto producto = this.cliente.getCarroCompra().get(i);
            this.esperarXsegundos(producto.getTiempoProcesamientoSegundos());
            System.out.println("Procesado el producto " + (i + 1) + " (" + producto.getNombre() + ") del cliente " 
                    + this.cliente.getNombre() + " -> Tiempo: " 
                    + (System.currentTimeMillis() - this.initialTime) / 1000 + "seg");
        }

        System.out.println("La cajera " + this.nombre + " HA TERMINADO DE PROCESAR " 
                + this.cliente.getNombre() + " EN EL TIEMPO: " 
                + (System.currentTimeMillis() - this.initialTime) / 1000 + "seg");
    }

    private void esperarXsegundos(int segundos) {
        try {
            Thread.sleep(segundos * 1000);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }
}
