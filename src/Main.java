public class Main {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria(30144455,"Valeria", 500000);

        cuenta.mostrarDatos();
        cuenta.depositar(60000);
        cuenta.mostrarDatos();
        cuenta.retirar(100000000);
        cuenta.mostrarDatos();
    }
}
