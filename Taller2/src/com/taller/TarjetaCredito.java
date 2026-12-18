package com.taller;

class TarjetaCredito extends MetodoPago implements Reembolsable {
    private double limiteCredito;

    public TarjetaCredito(String titular, double saldo, double limite) {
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

        if (limite < 0) {
            this.limiteCredito = 0.0;
        } else {
            this.limiteCredito = limite;
        }

        totalMetodosCreados++;
    }

    @Override
    public boolean procesarPago(double monto) {
        double comisionFija = 1.50;
        if (monto <= 0) {
            return false;
        }
        double total = monto + comisionFija;
        if (saldoDisponible + limiteCredito < total) {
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
        double bonificacion = 0.0;
        if (monto >= 500.0) {
            bonificacion = 5.0;
        }
        saldoDisponible = saldoDisponible + monto + bonificacion;
        return true;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }
}
