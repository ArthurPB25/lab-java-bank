public class ContaBancaria {
    private String titular;
    private double saldo ;

    public ContaBancaria(String nomeTitular) {
        this.titular = nomeTitular;

    }


    public double getSaldo() {
        return this.saldo;
    }

    public String getTitular() {
        return this.titular;
    }

    public void depositar(double valor){
       if(valor>0){
           this.saldo+=valor;
           System.out.println("Depósito de R$" + valor + " realizado com sucesso, saldo autal: R$" + this.saldo);
       }else{
           System.out.println("Valor inválido");

       }

    }

    public void sacar(double valor){
        if(valor<=saldo){
            saldo = saldo -valor;
            System.out.println("Saque feito com sucesso, seu saldo atual é de:  R$" + this.saldo);

        }else {
            System.out.println("Saque não permitido, o valor do saque excede o seu saldo, saldo atual: R$" + this.saldo);
        }

    }

}