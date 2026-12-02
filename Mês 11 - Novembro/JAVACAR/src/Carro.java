import java.time.LocalDate;

public class Carro {

    private String marca;
    private String modelo;
    private String placa;
    private String ano;
    private double preco;
    private LocalDate dataAquisicao;

    public Carro(String marca, String modelo, String placa, String ano, double preco, LocalDate dataAquisicao) {
        setMarca(marca);
        setModelo(modelo);
        setPlaca(placa);
        setPreco(preco);
        setAno(ano);
        setDataAquisicao(dataAquisicao);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.isBlank()) {
            throw new IllegalArgumentException("Erro, Marca Inválida!");
        }
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.isBlank()) {
            throw new IllegalArgumentException("Erro, Modelo Inválido!");
        }
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        if (placa == null || placa.isBlank()) {
            throw new IllegalArgumentException("Erro, Placa Inválida!");
        }
        this.placa = placa;
    }

    public String getAno() {
        return ano;
    }

    public void setAno(String ano) {
        if (ano == null || ano.isBlank()) {
            throw new IllegalArgumentException("Erro, Ano do Carro Inválido!");
        }
        this.ano = ano;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("Erro, Preço Inválido!");
        }
        this.preco = preco;
    }

    public LocalDate getDataAquisicao() {
        return dataAquisicao;
    }

    public void setDataAquisicao(LocalDate dataAquisicao) {
        if (dataAquisicao == null || dataAquisicao.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Erro, Ano de Aquisição Inválido!");
        }
        this.dataAquisicao = dataAquisicao;
    }

    public double calcularDepreciacao(int ano, int anoFuturo) {
        if (ano > 2016) {
            double resultado = Math.pow(1.07, anoFuturo);
            resultado = preco * resultado;
            setPreco(ano - resultado);
            return resultado;

        } else if (ano > 2016) {
            double resultado = Math.pow(1.05, anoFuturo);
            resultado = preco * resultado;
            setPreco(ano - resultado);
            return preco;

        }

        return preco;
    }

    @Override
    public String toString() {
        return "\nMarca: " + marca +
                "\nModelo: " + modelo +
                "\nPlaca: " + placa +
                "\nAno: " + ano +
                "\nPreco: R$" + preco +
                "\nData de Aquisicao: " + dataAquisicao;

    }
}
