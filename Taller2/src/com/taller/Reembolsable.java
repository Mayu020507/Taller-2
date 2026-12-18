package com.taller;

interface Reembolsable {
    boolean reembolsar(double monto);

    default void mostrarPoliticaReembolso() {
        System.out.println("Politica de reembolso estandar: aplica dentro de los 30 dias posteriores a la transaccion.");
    }
}
