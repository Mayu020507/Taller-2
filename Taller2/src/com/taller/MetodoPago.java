package com.taller;

abstract class MetodoPago {
    protected String titular;
    protected double saldoDisponible;
    protected String idAuditoria;
    public static int totalMetodosCreados = 0;
    public static String nombreBanco = "Banco Central";

    static {
        totalMetodosCreados = 0;
    }

    {
        idAuditoria = "AUD-" + (totalMetodosCreados + 1);
    }

    public MetodoPago() {
    }

    public MetodoPago(String titular, double saldo) {
        if (titular == null || titular.trim().isEmpty()) {
            this.titular = "Sin Titular";
        } else {
            this.titular = titular.trim();
        }

        if (saldo < 0) {
            this.saldoDisponible = 0.0;
        } else {
            this.saldoDisponible = saldo;
        }
    }


    public abstract boolean procesarPago(double monto);

    public boolean procesarPago(double monto, String moneda) {
        if (moneda == null || moneda.trim().isEmpty()) {
            return false;
        }
        return procesarPago(monto);
    }

    public boolean depositar(double monto) {
        if (monto <= 0) {
            return false;
        }
        double bonificacion = (monto >= 500.0) ? monto * 0.02 : 0.0;
        saldoDisponible = saldoDisponible + monto + bonificacion;
        return true;
    }

    public boolean retirar(double monto) {
        double comisionFija = 1.50;
        if (monto <= 0) {
            return false;
        }
        double totalDescontar = monto + comisionFija;
        if (saldoDisponible < totalDescontar) {
            return false;
        }
        saldoDisponible = saldoDisponible - totalDescontar;
        return true;
    }

    public static int getTotalCuentas() {
        return totalMetodosCreados;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldoDisponible() {
        return saldoDisponible;
    }
}
