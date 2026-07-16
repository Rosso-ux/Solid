public class VeiculoFactory {

    public static TransporteStrategy criarVeiculo(TipoVeiculo tipo) {

        switch (tipo) {

            case CARRO:
                return new TransporteCarro();

            case MOTO:
                return new TransporteMoto();

            default:
                throw new IllegalArgumentException("Tipo inválido");
        }

    }

}