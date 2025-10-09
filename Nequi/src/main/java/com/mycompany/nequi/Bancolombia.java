
package com.mycompany.nequi;

public class Bancolombia extends Banco {
    public Bancolombia(double saldo, String lema) {
        super(saldo, lema, 0.015); // 1.5% mensual
    }
}
