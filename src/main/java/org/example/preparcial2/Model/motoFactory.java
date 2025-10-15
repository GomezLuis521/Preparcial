package org.example.preparcial2.Model;

public class motoFactory {
    public static Moto crearMoto(String placa, String marca, int modelo) {
        return new MotoBuilder()
                .setPlaca(placa)
                .setMarca(marca)
                .setModelo(modelo)
                .build();
    }
}
