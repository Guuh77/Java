package com.locadora;

/**
 * Representa um Carro, que é uma especialização de Veículo.
 * Adiciona atributos específicos como a quantidade de portas e
 * implementa uma lógica própria para o cálculo da tarifa de locação.
 */
public class Carro extends Veiculo {

    private int quantidadePortas;

    private static final double TARIFA_BASE_CARRO = 150.00;
    private static final double ADICIONAL_POR_PORTA = 10.00;

    /**
     * Construtor para a classe Carro.
     *
     * @param placa A placa do carro.
     * @param marca A marca do carro.
     * @param modelo O modelo do carro.
     * @param ano O ano de fabricação do carro.
     * @param quantidadePortas A quantidade de portas do carro.
     */
    public Carro(String placa, String marca, String modelo, int ano, int quantidadePortas) {
        super(placa, marca, modelo, ano);
        this.quantidadePortas = quantidadePortas;
    }

    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    public void setQuantidadePortas(int quantidadePortas) {
        if (quantidadePortas <= 0) {
            throw new IllegalArgumentException("A quantidade de portas deve ser um valor positivo.");
        }
        this.quantidadePortas = quantidadePortas;
    }

    /**
     * Calcula a tarifa diária para um carro.
     * O cálculo é baseado em uma tarifa fixa mais um adicional por porta.
     * @return O valor da tarifa diária de locação.
     */
    @Override
    public double calcularTarifaDiaria() {
        return TARIFA_BASE_CARRO + (quantidadePortas * ADICIONAL_POR_PORTA);
    }

    @Override
    public String toString() {
        return "Carro{" +
               "placa='" + getPlaca() + '\'' +
               ", modelo='" + getModelo() + '\'' +
               ", quantidadePortas=" + quantidadePortas +
               ", tarifaDiaria=" + calcularTarifaDiaria() +
               '}';
    }
}
