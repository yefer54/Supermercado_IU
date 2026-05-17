package backend.models;

import java.util.List;

public class Cliente {
    private String nombre;
    private List<Producto> carroCompra;

    public Cliente(String nombre, List<Producto> carroCompra) {
        this.nombre = nombre;
        this.carroCompra = carroCompra;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Producto> getCarroCompra() {
        return carroCompra;
    }

    public void setCarroCompra(List<Producto> carroCompra) {
        this.carroCompra = carroCompra;
    }
}
