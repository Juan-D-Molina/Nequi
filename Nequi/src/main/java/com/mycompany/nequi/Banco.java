
package com.mycompany.nequi;

public abstract class Banco {
    protected double saldo;
    protected String lema;
    protected double interes; // interés mensual

    public Banco(double saldo, String lema, double interes) {
        this.saldo = saldo;
        this.lema = lema;
        this.interes = interes;
    }

    public double getSaldo() {
        return saldo;
    }

    public void asignarDinero(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
        }
    }

    public boolean retirarDinero(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            return true;
        }
        return false;
    }

    public void aplicarInteresPrestamo(double monto) {
        saldo += monto * interes; // el banco gana por intereses
    }

    public String getLema() {
        return lema;
    }

    public double getInteres() {
        return interes;
    }
}
