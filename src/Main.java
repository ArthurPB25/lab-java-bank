import java.sql.SQLOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("XXXXXXXX");

        System.out.println("Titular da conta: " + conta.getTitular());
        System.out.println("Saldo da conta: " + conta.getSaldo());

        conta.depositar(50.00);

        conta.sacar(25.00);

    }
}