import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locadora locadora = new Locadora();

        Carro carro1 = new Carro("Porsche", "Cayanne", "EUY-4317", 2027, 2350, 4);
        Moto moto1 = new Moto("Honda", "S100RR", 2025, "XAZ-1202", 1500, 1000);

        //System.out.println(carro1.exibirDados());
        //System.out.println(moto1.exibirDados());

        locadora.adicionarVeiculo(carro1);
        locadora.adicionarVeiculo(moto1);

        System.out.println("==== CARROS DISPONÍVEIS ====");
        locadora.listarVeiculo();

        System.out.println("\nDigite o ID do Veículo a ser alugado: ");
        int veiculoEscolhido = sc.nextInt();

        System.out.println("Quantos dias você gostaria de alugar?");
        int dias = sc.nextInt();

        locadora.aluguelVeiculo(dias,veiculoEscolhido);
    }
}
