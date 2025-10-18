package contas;
import excessao.SaldoInsuficienteException;

public class ContaCorrente extends Conta{

    public ContaCorrente(int numero, String titular, double saldo) {
        super(numero, titular, saldo);
    }

    public void sacar(double valor) throws SaldoInsuficienteException{
        if(valor > saldo){
            throw new SaldoInsuficienteException("SALDO INSUFICIENTE");
        }else{
            this.saldo -= valor;
        }
    }

}
