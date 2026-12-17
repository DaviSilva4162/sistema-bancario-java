public class Saque {

    public static double sacar(double saldo, double valor) {

        if (valor > 0 && valor <= saldo) {
            return saldo - valor;
        }

        return saldo;
    }
}