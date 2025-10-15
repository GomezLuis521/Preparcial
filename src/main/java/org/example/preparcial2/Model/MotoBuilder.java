package org.example.preparcial2.Model;

public class MotoBuilder {
    private String placa;
    private String marca;
    private int modelo;

    public MotoBuilder setPlaca(String placa) {
        this.placa = placa;
        return this;
    }

    public MotoBuilder setMarca(String marca) {
        this.marca = marca;
        return this;
    }

    public MotoBuilder setModelo(int modelo) {
        this.modelo = modelo;
        return this;
    }

    public Moto build() {
        return new Moto(placa, marca, modelo);
    }
}
