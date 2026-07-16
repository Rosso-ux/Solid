public class Main {

    public static void main(String[] args) {

        // Builder
        Veiculo veiculo = new VeiculoBuilder()
                .setModelo("Civic")
                .setCor("Preto")
                .setAno(2024)
                .build();

        System.out.println("=== Builder ===");
        System.out.println(veiculo);

        System.out.println();

        // Factory + Strategy

        System.out.println("=== Factory + Strategy ===");

        TransporteStrategy transporte;

        transporte = VeiculoFactory.criarVeiculo(TipoVeiculo.CARRO);
        transporte.transportar();

        transporte = VeiculoFactory.criarVeiculo(TipoVeiculo.MOTO);
        transporte.transportar();
    }
}