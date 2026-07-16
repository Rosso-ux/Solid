public class VeiculoBuilder {

    private String modelo;
    private String cor;
    private int ano;

    public VeiculoBuilder setModelo(String modelo) {
        this.modelo = modelo;
        return this;
    }

    public VeiculoBuilder setCor(String cor) {
        this.cor = cor;
        return this;
    }

    public VeiculoBuilder setAno(int ano) {
        this.ano = ano;
        return this;
    }

    public Veiculo build() {
        return new Veiculo(modelo, cor, ano);
    }
}