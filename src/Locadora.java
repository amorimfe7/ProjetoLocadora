import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.text.NumberFormat;

public class Locadora {
    private List<Veiculo> frota;

    Locale brasil = new Locale("pt", "BR");
    NumberFormat moedaReal = NumberFormat.getCurrencyInstance(brasil);

    public Locadora(){
        this.frota = new ArrayList<>();
    }

    public void adicionarVeiculo(Veiculo veiculo){
        frota.add(veiculo);
    }

    public void listarVeiculo(){
        for(int i=0; i < frota.size(); i++){
            Veiculo v = frota.get(i);

            System.out.printf(
                    "[%d] %s %s %s | Diária: %s%n",
                    i,
                    v.getMarca(),
                    v.getModelo(),
                    v.getPlaca(),
                    moedaReal.format(v.calcularDiaria())
            );
        }
    }

    public void aluguelVeiculo(int dias, int idVeiculo){
        Veiculo veiculo = frota.get(idVeiculo);

        double valorDiaria = veiculo.calcularDiaria();

        double valorAluguel = (dias * valorDiaria);

        System.out.println(moedaReal.format(valorAluguel));

        System.out.printf(
                "%n=== Resumo do Orçamento ===%n" +
                        "Veículo: %s %s%n" +
                        "Placa: %s%n" +
                        "Qtd dias: %d%n" +
                        "Valor Diária: %.2f%n" +
                        "Valor Final: %.2f%n",
                veiculo.getMarca(),
                veiculo.getModelo(),
                veiculo.getPlaca(),
                dias,
                valorDiaria,
                valorAluguel
        );
    }

    public List<Veiculo> getFrota(){
        return frota;
    }
}
