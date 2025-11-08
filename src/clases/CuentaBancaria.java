package clases;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CuentaBancaria {

    private double saldo;
    private Persona titular;
    private int numeroCuenta;

    // Guarda las cuentas creadas        
    public static List<CuentaBancaria> listaDeCuentasBancarias = new ArrayList<>();

    // constructor
    public CuentaBancaria(double saldoInicial, Persona titular) {
        this.saldo = saldoInicial;
        this.titular = titular;

        // crea numeroCuenta aleatoriamente
        Random random = new Random();
        this.numeroCuenta = 100000 + random.nextInt(900000);

        listaDeCuentasBancarias.add(this);
        //System.out.println("Cuenta creada. Número: " + this.numeroCuenta);
    }

    // Getters y Setters
    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Persona getTitular() {
        return titular;
    }

    public void setTitular(Persona titular) {
        this.titular = titular;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    // Deposita monto
    public void depositar(double monto) {
        this.saldo += monto;
        System.out.println("Depósito de $" + monto + " realizado. Saldo actual: $" + this.saldo);
    }

    // Retira monto
    public void retirar(double monto) {
        if (this.saldo >= monto) {
            this.saldo -= monto;
            System.out.println("Retiro de $" + monto + " realizado. Saldo actual: $" + this.saldo);
        } else {
             System.out.println("Retiro fallido: Saldo insuficiente. Saldo actual: $" + this.saldo);
        }
    }

    // Muestra info de cuenta y la persona dueña de la cuenta
    public void despliegaInformacion() {
        System.out.println("==INFORMACIÓN DE LA CUENTA===");
        System.out.println("Número de Cuenta: " + this.numeroCuenta);
        System.out.println("Saldo Actual: $" + String.format("%.2f", this.saldo));
        System.out.println("Titular:");
        this.titular.despliegaInformacion();
        System.out.println("============================?");
    }

    // Muestra todas las cuentas
    public static void imprimeInformacionDeTodasLasCuentas() {
        System.out.println("=== LISTADO DE TODAS LAS CUENTAS BANCARIAS CREADAS ===");
        if (listaDeCuentasBancarias.isEmpty()) {
            System.out.println("No hay cuentas bancarias registradas.");
            return;
        }

        for (CuentaBancaria cuenta : listaDeCuentasBancarias) {
            cuenta.despliegaInformacion();
            System.out.println();
        }
        System.out.println();
    }
}
