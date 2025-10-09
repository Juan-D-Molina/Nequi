
package com.mycompany.nequi;

public class BBVA extends Banco {
    public BBVA(double saldo, String lema) {
        super(saldo, lema, 0.02); // 2% mensual
    }
}
