package org.example.preparcial2.Model;

public abstract class MotoDecorator extends Moto {
    protected Moto moto;

    public MotoDecorator(String placa, String marca, int modelo) {
        super(placa, marca, modelo);
        this.moto = new Moto(placa, marca, modelo);
    }

    public abstract String getDescripcion();
}
