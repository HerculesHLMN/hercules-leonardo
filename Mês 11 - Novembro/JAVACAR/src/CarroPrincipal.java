import java.text.DecimalFormat;
import java.time.LocalDate;

public class CarroPrincipal {
    public static void main(String[] args) {


        Carro c1 = new Carro("Volkswagen", "Gol", "FTX2A45",
                "2010", 21000, LocalDate.of(2025, 3, 14));

        Carro c2 = new Carro("Chevrolet", "Onix", "JKM9B12",
                "2015", 38000, LocalDate.of(2025, 11, 29));

        Carro c3 = new Carro("Honda", "Civic", "LPR4C67",
                "2010", 34000, LocalDate.of(2024, 6, 7));

        Carro c4 = new Carro("Chevrolet", "Cruze", "QWE7D89",
                "2019", 79000, LocalDate.of(2026, 1, 18));

        Carro c5 = new Carro("Volkswagen", "Polo", "ZTR1F23",
                "2019", 58000, LocalDate.of(2025, 8, 25));

        Revendedora r1 = new Revendedora();

        r1.adicionarCarros(c1);
        r1.adicionarCarros(c2);
        r1.adicionarCarros(c3);
        r1.adicionarCarros(c4);
        r1.adicionarCarros(c5);

        System.out.println(r1.obterCarroPorPlaca("LPR4C67"));
        System.out.println(r1.obterCarroMaisCaroDeterminadoAno("2019"));
        System.out.println(r1.obterCarrosMarcaIntervaloPreco("Chevrolet",38000, 79000));



        System.out.println("Resultado da Depreciação: R$ " + (c4.calcularDepreciacao(2015, 2027)));



    }
}
