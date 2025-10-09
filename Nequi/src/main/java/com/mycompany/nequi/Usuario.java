
package com.mycompany.nequi;

public class Usuario {
    private String nombre;
    private String numeroCuenta;
    private String contrasena;
    private Banco banco;
    private double deuda;

    public Usuario(String nombre, String numeroCuenta, String contrasena, Banco banco) {
        this.nombre = nombre;
        this.numeroCuenta = numeroCuenta;
        this.contrasena = contrasena;
        this.banco = banco;
        this.deuda = 0;
    }

    public Banco getBanco() {
        return banco;
    }

    public String asignarDinero(double cantidad) {
        banco.asignarDinero(cantidad);
        ReciboDigital.generar(nombre, numeroCuenta, "Depósito", cantidad, banco.getSaldo());
        return "Depósito exitoso de $" + cantidad + ". Saldo actual: $" + banco.getSaldo();
    }

    public String retirarDinero(double cantidad) {
        if (banco.retirarDinero(cantidad)) {
            ReciboDigital.generar(nombre, numeroCuenta, "Retiro", cantidad, banco.getSaldo());
            return "Retiro exitoso de $" + cantidad + ". Saldo actual: $" + banco.getSaldo();
        }
        return "Fondos insuficientes para retirar $" + cantidad;
    }

    public String pedirCredito(double monto, int plazo) {
        if (monto <= 0 || plazo <= 0) {
            return "Monto y plazo deben ser mayores que cero.";
        }

        double interesMensual = banco.getInteres();

        double deudaTotal;
        if (plazo >= 2) {
            deudaTotal = monto * Math.pow(1 + interesMensual, plazo); // interés compuesto mensual
        } else {
            deudaTotal = monto + (monto * interesMensual); // interés simple para 1 mes
        }

        deuda += deudaTotal;
        banco.asignarDinero(monto);

        ReciboDigital.generar(nombre, numeroCuenta, "Crédito solicitado", monto, banco.getSaldo());

        return "Crédito aprobado por $" + monto + ". Deuda total a pagar: $" + String.format("%.2f", deudaTotal);
    }

    public String pagarCuota(double cantidad) {
        if (cantidad <= 0) {
            return "La cantidad a pagar debe ser mayor que cero.";
        }

        if (banco.retirarDinero(cantidad)) {
            deuda -= cantidad;
            if (deuda < 0) deuda = 0;
            ReciboDigital.generar(nombre, numeroCuenta, "Pago de crédito", cantidad, banco.getSaldo());
            return "Pago realizado de $" + cantidad + ". Deuda restante: $" + String.format("%.2f", deuda) + ". Saldo actual: $" + banco.getSaldo();
        }
        return "No hay suficiente saldo para pagar la cuota.";
    }
}
