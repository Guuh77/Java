package com.locadora;

/**
 * Representa uma Motocicleta, uma especialização de Veículo.
 * Adiciona o atributo de cilindrada e possui uma lógica de cálculo
 * de tarifa que pode variar conforme a potência do motor.
 */
public class Moto extends Veiculo {

    private int cilindrada;

    private static final double TARIFA_BASE_MOTO = 100.00;
    private static final double FATOR_CILINDRADA = 0.05; // Adicional por cilindrada

    /**
     * Construtor para a classe Moto.
     *
     * @param placa A placa da moto.
     * @param marca A marca da moto.
     * @param modelo O modelo da moto.
     * @param ano O ano de fabricação da moto.
     * @param cilindrada A cilindrada da moto em cm³.
     */
    public Moto(String placa, String marca, String modelo, int ano, int cilindrada) {
        super(placa, marca, modelo, ano);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        if (cilindrada <= 0) {
            throw new IllegalArgumentException("A cilindrada deve ser um valor positivo.");
        }
        this.cilindrada = cilindrada;
    }

    /**
     * Calcula a tarifa diária para uma moto.
     * O valor é composto por uma base mais um adicional proporcional à cilindrada.
     * @return O valor da tarifa diária de locação.
     */
    @Override
    public double calcularTarifaDiaria() {
        return TARIFA_BASE_MOTO + (cilindrada * FATOR_CILINDRADA);
    }

    @Override
    public String toString() {
        return "Moto{" +
               "placa='" + getPlaca() + '\'' +
               ", modelo='" + getModelo() + '\'' +
               ", cilindrada=" + cilindrada +
               ", tarifaDiaria=" + calcularTarifaDiaria() +
               '}';
    }
}
