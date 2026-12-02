import java.util.ArrayList;
import java.util.List;

public class Revendedora {

    private List<Carro> carrosRevendedora;

    public Revendedora() {
        carrosRevendedora = new ArrayList<Carro>();

    }

    public void adicionarCarros(Carro c) {
        carrosRevendedora.add(c);

    }

    public List <Carro> obterCarrosMarcaIntervaloPreco(String marca, double precoMin, double precoMax) {
        List<Carro> carrosMarcaIntervaloPreco = new ArrayList<>();

        for (Carro c : carrosRevendedora) {
            if (c.getMarca().equals(marca) && c.getPreco() >= precoMin && c.getPreco() <= precoMax) {
                carrosMarcaIntervaloPreco.add(c);
            }
        }

        return carrosMarcaIntervaloPreco;
    }

    public Carro obterCarroMaisCaroDeterminadoAno(String ano) {
        Carro carroMaisCaroDeterminadoAno = null;
        double precoMaior = Double.MIN_VALUE;

        for (Carro c : carrosRevendedora) {
            if (ano.equals(c.getAno()) && c.getPreco() > precoMaior) {
                carroMaisCaroDeterminadoAno = c;
                precoMaior = c.getPreco();
            }
        }

        return carroMaisCaroDeterminadoAno;
    }

    public Carro obterCarroPorPlaca(String placa) {
        for (Carro c : carrosRevendedora) {
            if (c.getPlaca().equals(placa)) {
                return c;
            }
        }

        return null;
    }
}
