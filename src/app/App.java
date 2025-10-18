package app;
import contas.ContaCorrente;
import excessao.SaldoInsuficienteException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        String linha;
        try (BufferedReader br = new BufferedReader(new FileReader("conta.txt"))) {
            linha = br.readLine();
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
            return;
        }

        String[] partes = linha.split(",");
        int numero = Integer.parseInt(partes[0]);
        String titular = partes[1];
        double saldo = Double.parseDouble(partes[2]);

        ContaCorrente conta = new ContaCorrente(numero, titular, saldo);

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o valor para saque: ");
        double valorSaque = sc.nextDouble();

        try {
            conta.sacar(valorSaque);
            System.out.println("Saque realizado com sucesso!");
        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("conta_atualizada.txt"))) {
            bw.write(conta.getNumero() + "," + conta.getTitular() + "," + conta.getSaldo());
            System.out.println("Conta atualizada salva em conta_atualizada.txt");
            conta.imprimirDados();
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }

        sc.close();
    }


    
}
