
package com.mycompany.nequi;

public class BancoDeBogota extends Banco {
    public BancoDeBogota(double saldo, String lema) {
        super(saldo, lema, 0.03); // 3% mensual
    }
}
