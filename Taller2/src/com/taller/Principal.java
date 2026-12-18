package com.taller;

public class Principal {
    public static void main(String[] args) {
        System.out.println("=== Banco inicial ===");
        System.out.println("Banco: " + MetodoPago.nombreBanco);
        System.out.println("Total metodos creados: " + MetodoPago.totalMetodosCreados);
        System.out.println("Total cuentas (estatico): " + MetodoPago.getTotalCuentas());

        TarjetaCredito cuentaAna = new TarjetaCredito("Ana Lopez", 300.0, 500.0);
        TransferenciaBancaria cuentaCarlos = new TransferenciaBancaria("Carlos Ruiz", 100.0);

        System.out.println("\n--- Ana Lopez ---");
        System.out.println("Ana Lopez - ID auditoria: " + cuentaAna.idAuditoria);
        System.out.println("Ana Lopez - depositar 600: " + cuentaAna.depositar(600.0));
        System.out.println("Ana Lopez - retirar 200: " + cuentaAna.retirar(200.0));
        System.out.println("Ana Lopez - reembolsar 50: " + cuentaAna.reembolsar(50.0));
        System.out.println("Ana Lopez - procesar pago 120: " + cuentaAna.procesarPago(120.0));
        System.out.println("Ana Lopez - procesar pago 80 USD: " + cuentaAna.procesarPago(80.0, "USD"));
        System.out.print("Ana Lopez - ");
        cuentaAna.mostrarPoliticaReembolso();

        System.out.println("\n--- Carlos Ruiz ---");
        System.out.println("Carlos Ruiz - ID auditoria: " + cuentaCarlos.idAuditoria);
        System.out.println("Carlos Ruiz - depositar 150: " + cuentaCarlos.depositar(150.0));
        System.out.println("Carlos Ruiz - retirar 500: " + cuentaCarlos.retirar(500.0));
        System.out.println("Carlos Ruiz - reembolsar 25: " + cuentaCarlos.reembolsar(25.0));
        System.out.println("Carlos Ruiz - procesar pago 50: " + cuentaCarlos.procesarPago(50.0));
        System.out.println("Carlos Ruiz - procesar pago 40 EUR: " + cuentaCarlos.procesarPago(40.0, "EUR"));
        System.out.print("Carlos Ruiz - ");
        cuentaCarlos.mostrarPoliticaReembolso();

        MetodoPago.nombreBanco = "Banco Nacional";
        System.out.println("\n=== Cierre ===");
        System.out.println("Banco actualizado: " + MetodoPago.nombreBanco);
        System.out.println("Total metodos creados: " + MetodoPago.totalMetodosCreados);
        System.out.println("Total cuentas (estatico): " + MetodoPago.getTotalCuentas());
    }
}
