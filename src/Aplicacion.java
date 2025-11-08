import clases.CuentaBancaria;
import clases.Persona;

public class Aplicacion {
    public static void main(String[] args) {
        
        // Crear 3 instancias de clase Persona
        Persona persona1 = new Persona("Ana Rodriguez", 25);
        Persona persona2 = new Persona("Mateo Olivares", 28);
        Persona persona3 = new Persona("Ariel Lagos", 30);

        // Crear 3 instancia de CuentaBancaria, con su saldo inicial
        CuentaBancaria cuentaA = new CuentaBancaria(150000, persona1);
        CuentaBancaria cuentaB = new CuentaBancaria(350000, persona2);
        CuentaBancaria cuentaC = new CuentaBancaria(750000, persona3);

        // Crear operaciones de deposito y retiro
        System.out.println("OPERACIONES DE DEPÓSITO Y RETIRO");

        System.out.println("Realizando depósito y retiro en cuenta de: " +cuentaA.getTitular().getNombre());
        cuentaA.depositar(30000);
        cuentaA.retirar(170000);
        cuentaA.retirar(50000);
        System.out.println("== Saldo FINAL de " + cuentaA.getTitular().getNombre() + " es: $" + cuentaA.getSaldo() + " ==");
        System.out.println();


        System.out.println("Realizando depósito y retiro en cuenta de: " +cuentaB.getTitular().getNombre());
        cuentaB.depositar(30000);
        cuentaB.depositar(170000);
        cuentaB.retirar(20000);
        System.out.println("== Saldo FINAL de " + cuentaB.getTitular().getNombre() + " es: $" + cuentaB.getSaldo() + " ==");
        System.out.println();

        System.out.println("Realizando depósito y retiro en cuenta de: " +cuentaC.getTitular().getNombre());
        cuentaC.depositar(30000);
        cuentaC.retirar(170000);
        cuentaC.retirar(20000);  
        System.out.println("== Saldo FINAL de " + cuentaC.getTitular().getNombre() + " es: $" + cuentaC.getSaldo() + " ==");
        System.out.println(); 

        // Mostrando todas las cuentas bancarias
        CuentaBancaria.imprimeInformacionDeTodasLasCuentas();


        // Gracias
        // Joselyn González Mamani

    
    }    
    
}
