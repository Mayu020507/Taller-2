package com.taller;

class TransferenciaBancaria extends MetodoPago implements Reembolsable {
    private static final double COMISION_FIJA = 1.50;

    public TransferenciaBancaria(String titular, double saldo) {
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

        totalMetodosCreados++;
    }

    @Override
    public boolean procesarPago(double monto) {
        double comisionLocal = COMISION_FIJA;
        if (monto <= 0) {
            return false;
        }
        double total = monto + comisionLocal;
        if (saldoDisponible < total) {
            return false;
        }
        saldoDisponible = saldoDisponible - total;
        return true;
    }

    @Override
    public boolean reembolsar(double monto) {
        if (monto <= 0) {
            return false;
        }
        saldoDisponible = saldoDisponible + monto;
        return true;
    }
}
