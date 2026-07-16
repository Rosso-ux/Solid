public class TransporteCarro implements TransporteStrategy {

    @Override
    public void transportar() {
        System.out.println("Transportando utilizando um carro.");
    }
}