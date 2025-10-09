
package com.mycompany.nequi;

public class Nequi {
    public static void main(String[] args) {
        Teclado teclado = new Teclado();

        String nombre = teclado.leerTexto("Ingrese su nombre: ");
        String numeroCuenta = teclado.leerTexto("Ingrese su número de cuenta: ");
        String contrasena = teclado.leerTexto("Ingrese su contraseña: ");

        System.out.println("\n--- Seleccione su banco ---");
        System.out.println("1. Bancolombia");
        System.out.println("2. Banco de Bogotá");
        System.out.println("3. BBVA");

        int opcionBanco = teclado.leerEntero("Opción: ");
        Banco banco;

        switch (opcionBanco) {
            case 1 -> banco = new Bancolombia(1000, "El Banco de todos");
            case 2 -> banco = new BancoDeBogota(1000, "Tradición y confianza");
            case 3 -> banco = new BBVA(1000, "Creando Oportunidades");
            default -> {
                System.out.println("Opción inválida, se asigna Bancolombia por defecto.");
                banco = new Bancolombia(1000, "El Banco de todos");
            }
        }

        Usuario usuario = new Usuario(nombre, numeroCuenta, contrasena, banco);

        int opcion;
        do {
            System.out.println("\n--- Menú de Operaciones ---");
            System.out.println("1. Depositar dinero");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Pedir crédito");
            System.out.println("4. Pagar cuota de crédito");
            System.out.println("5. Consultar saldo");
            System.out.println("6. Salir");

            opcion = teclado.leerEntero("Elija una opción: ");

            switch (opcion) {
                case 1 -> System.out.println(usuario.asignarDinero(
                        teclado.leerCantidad("Ingrese la cantidad a depositar: ")));

                case 2 -> System.out.println(usuario.retirarDinero(
                        teclado.leerCantidad("Ingrese la cantidad a retirar: ")));

                case 3 -> {
                    double monto = teclado.leerCantidad("Ingrese el monto del crédito: ");
                    int plazo = teclado.leerEntero("Ingrese el plazo en meses: ");
                    System.out.println(usuario.pedirCredito(monto, plazo));
                }

                case 4 -> System.out.println(usuario.pagarCuota(
                        teclado.leerCantidad("Ingrese el monto de la cuota a pagar: ")));

                case 5 -> System.out.println("Saldo actual: $" + usuario.getBanco().getSaldo());

                case 6 -> System.out.println("Gracias por usar el sistema bancario. ¡Adiós!");

                default -> System.out.println("Opción inválida. Intente de nuevo.");
            }

        } while (opcion != 6);
    }
}
              