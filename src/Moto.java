public class Moto extends Veiculo {
    private int qtdCilindrada;

    public Moto(String marca, String modelo, int ano, String placa, double precoBase, int qtdCilindrada){
        super(marca, modelo, ano, placa, precoBase);
        this.qtdCilindrada = qtdCilindrada;
    }

    @Override
    public double calcularDiaria() {

        if(qtdCilindrada > 300){
            return getPrecoBase() * 1.15;
        }
        return getPrecoBase();
    }

    @Override
    public String exibirDados(){
        return super.exibirDados() + " " + qtdCilindrada;
    }
}
