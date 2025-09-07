package com.locadora;

/**
 * Representa um Veículo Utilitário, uma especialização de Veículo.
 * Adiciona o atributo de capacidade de carga e tem uma tarifa de locação
 * que leva em conta essa capacidade.
 */
public class Utilitario extends Veiculo {

    private double capacidadeCargaKg;

    private static final double TARIFA_BASE_UTILITARIO = 200.00;
    private static final double FATOR_CARGA = 0.10; // Adicional por quilo de capacidade

    /**
     * Construtor para a classe Utilitario.
     *
     * @param placa A placa do utilitário.
     * @param marca A marca do utilitário.
     * @param modelo O modelo do utilitário.
     * @param ano O ano de fabricação do utilitário.
     * @param capacidadeCargaKg A capacidade de carga em quilogramas.
     */
    public Utilitario(String placa, String marca, String modelo, int ano, double capacidadeCargaKg) {
        super(placa, marca, modelo, ano);
        this.capacidadeCargaKg = capacidadeCargaKg;
    }

    public double getCapacidadeCargaKg() {
        return capacidadeCargaKg;
    }

    public void setCapacidadeCargaKg(double capacidadeCargaKg) {
        if (capacidadeCargaKg <= 0) {
            throw new IllegalArgumentException("A capacidade de carga deve ser um valor positivo.");
        }
        this.capacidadeCargaKg = capacidadeCargaKg;
    }

    /**
     * Calcula a tarifa diária para um veículo utilitário.
     * A tarifa é composta por um valor base mais um adicional baseado na capacidade de carga.
     * @return O valor da tarifa diária de locação.
     */
    @Override
    public double calcularTarifaDiaria() {
        return TARIFA_BASE_UTILITARIO + (capacidadeCargaKg * FATOR_CARGA);
    }

    @Override
    public String toString() {
        return "Utilitario{" +
               "placa='" + getPlaca() + '\'' +
               ", modelo='" + getModelo() + '\'' +
               ", capacidadeCargaKg=" + capacidadeCargaKg +
               ", tarifaDiaria=" + calcularTarifaDiaria() +
               '}';
    }
}
