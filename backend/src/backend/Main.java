package backend;

import backend.models.Cliente;
import backend.models.Producto;
import backend.threads.Cajera;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        // Creación de algunos productos
        Producto producto1 = new Producto("Leche", 2.5, 1);
        Producto producto2 = new Producto("Pan", 1.0, 2);
        Producto producto3 = new Producto("Huevos", 3.0, 1);
        Producto producto4 = new Producto("Carne", 10.0, 3);
        Producto producto5 = new Producto("Manzanas", 2.0, 2);

        // Crear listas de productos (carro de compra)
        List<Producto> carroCliente1 = new ArrayList<>(Arrays.asList(producto1, producto2, producto3));
        List<Producto> carroCliente2 = new ArrayList<>(Arrays.asList(producto1, producto4, producto5));

        // Crear clientes
        Cliente cliente1 = new Cliente("Cliente 1", carroCliente1);
        Cliente cliente2 = new Cliente("Cliente 2", carroCliente2);

        // Registrar tiempo de inicio
        long initialTime = System.currentTimeMillis();

        // Crear cajeras (hilos)
        Cajera cajera1 = new Cajera("Cajera 1", cliente1, initialTime);
        Cajera cajera2 = new Cajera("Cajera 2", cliente2, initialTime);

        // Iniciar el proceso de cobro (hilos en paralelo)
        cajera1.start();
        cajera2.start();
    }
}
