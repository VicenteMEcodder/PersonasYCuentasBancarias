package Clases;

import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria {
    private static ArrayList<CuentaBancaria> listaDeCuentasBancarias = new ArrayList<>();
    private String numeroCuenta;
    private String titular;
    private double saldo;

    public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
        listaDeCuentasBancarias.add(this);

        
    }
        public CuentaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
        this.numeroCuenta = generarNumeroCuenta();
        listaDeCuentasBancarias.add(this);
    }

private String generarNumeroCuenta(){
    Random random = new Random();
    int numero = random.nextInt(900000) + 100000;
    return String.format("%06d", numero);
}
    public String getNumeroCuenta() {
        return numeroCuenta;
    }
    public String getTitular() {
        return titular;
    }
    public double getSaldo() {
        return saldo;
    }
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito exitoso. Nuevo saldo: " + saldo);
        } else {
            System.out.println("Cantidad inválida para depósito.");
        }
    }
    public void retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println("Retiro exitoso. Nuevo saldo: " + saldo);
        } else {
            System.out.println("Cantidad inválida para retiro.");
        }
    }
    public static ArrayList<CuentaBancaria> getListaDeCuentasBancarias() {
        return listaDeCuentasBancarias;
    }
    public void mostrarInformacion() {
        System.out.println("Número de Cuenta: " + numeroCuenta);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
    }

    public void transferir(CuentaBancaria destino, double cantidad) {
        if (cantidad > 0 && cantidad <= this.saldo) {
            this.retirar(cantidad);
            destino.depositar(cantidad);
            System.out.println("Transferencia exitosa de $" + cantidad + " a la cuenta " + destino.getNumeroCuenta());
        } else {
            System.out.println("Cantidad inválida para transferencia.");
        }
    }

    public static ArrayList<CuentaBancaria> getTodasLasCuentas() {
        return new ArrayList<>(listaDeCuentasBancarias);
    }
    
    public static int getCantidadTotalCuentas() {
        return listaDeCuentasBancarias.size();
    }
    
    public static double getSaldoTotalBanco() {
        double total = 0;
        for (CuentaBancaria cuenta : listaDeCuentasBancarias) {
            total += cuenta.getSaldo();
        }
        return total;
    }
}

