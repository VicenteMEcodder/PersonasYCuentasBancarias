import Clases.Persona;
import Clases.CuentaBancaria;

public class App {
    public static void main(String[] args) throws Exception {
        Persona persona1 = new Persona("Ana Garcia", 25);
        Persona persona2 = new Persona("Carlos Lopez", 30);
        Persona persona3 = new Persona("Maria Rodriguez", 28);
        
        CuentaBancaria cuenta1 = new CuentaBancaria(persona1.getNombre(), 1500.0);
        CuentaBancaria cuenta2 = new CuentaBancaria(persona2.getNombre(), 2500.0);
        CuentaBancaria cuenta3 = new CuentaBancaria(persona3.getNombre(), 3500.0);

        System.out.println("PERSONAS CREADAS");
        System.out.println("Persona 1: " + persona1.getNombre() + ", " + persona1.getEdad() + " años");
        System.out.println("Persona 2: " + persona2.getNombre() + ", " + persona2.getEdad() + " años");
        System.out.println("Persona 3: " + persona3.getNombre() + ", " + persona3.getEdad() + " años");
        
        System.out.println("CUENTAS BANCARIAS CREADAS");
        System.out.println("Cuenta 1 - Número: " + cuenta1.getNumeroCuenta() + 
            ", Titular: " + cuenta1.getTitular() + ", Saldo: $" + cuenta1.getSaldo());
        System.out.println("Cuenta 2 - Número: " + cuenta2.getNumeroCuenta() + 
            ", Titular: " + cuenta2.getTitular() + ", Saldo: $" + cuenta2.getSaldo());
        System.out.println("Cuenta 3 - Número: " + cuenta3.getNumeroCuenta() + 
            ", Titular: " + cuenta3.getTitular() + ", Saldo: $" + cuenta3.getSaldo());
        
        System.out.println("ESTADISTICAS DEL BANCO");
        System.out.println("Total de cuentas creadas: " + CuentaBancaria.getCantidadTotalCuentas());
        System.out.println("Saldo total en el banco: $" + CuentaBancaria.getSaldoTotalBanco());
        
        System.out.println("OPERACIONES BANCARIAS");
        cuenta1.depositar(500.0);
        cuenta2.retirar(300.0);
        cuenta1.transferir(cuenta3, 200.0);
        
        System.out.println("\n=== SALDOS ACTUALIZADOS ===");
        System.out.println("Cuenta " + cuenta1.getNumeroCuenta() + " - Saldo: $" + cuenta1.getSaldo());
        System.out.println("Cuenta " + cuenta2.getNumeroCuenta() + " - Saldo: $" + cuenta2.getSaldo());
        System.out.println("Cuenta " + cuenta3.getNumeroCuenta() + " - Saldo: $" + cuenta3.getSaldo());
        System.out.println("Nuevo saldo total en el banco: $" + CuentaBancaria.getSaldoTotalBanco());
    }
} 