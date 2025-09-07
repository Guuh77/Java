package com.locadora;

import java.util.regex.Pattern;

/**
 * Classe abstrata que representa um veículo genérico na locadora.
 * Define os atributos e comportamentos comuns a todos os veículos,
 * como placa, marca, modelo e ano. Também define um contrato para
 * o cálculo da tarifa de locação, que deve ser implementado por suas subclasses.
 */
public abstract class Veiculo {

    private String placa;
    private String marca;
    private String modelo;
    private int ano;
    private boolean disponivel = true; // Por padrão, um veículo novo está disponível

    // Padrão de placa (formato Mercosul e antigo)
    private static final Pattern PLACA_PATTERN = Pattern.compile(
        "^[A-Z]{3}[0-9][A-Z][0-9]{2}$|^[A-Z]{3}-?[0-9]{4}$"
    );

    /**
     * Construtor para a classe Veiculo.
     *
     * @param placa A placa do veículo.
     * @param marca A marca do veículo.
     * @param modelo O modelo do veículo.
     * @param ano O ano de fabricação do veículo.
     */
    public Veiculo(String placa, String marca, String modelo, int ano) {
        this.setPlaca(placa); // Usa o setter para validação
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    /**
     * Método abstrato para calcular a tarifa diária de locação.
     * Cada subclasse (Carro, Moto, Utilitario) deverá implementar sua própria lógica de cálculo.
     * @return O valor da tarifa diária.
     */
    public abstract double calcularTarifaDiaria();

    // Getters e Setters

    public String getPlaca() {
        return placa;
    }

    /**
     * Define a placa do veículo, aplicando uma validação de formato.
     * @param placa A placa a ser definida.
     */
    public void setPlaca(String placa) {
        if (placa == null || !PLACA_PATTERN.matcher(placa.replace("-", "")).matches()) {
            throw new IllegalArgumentException("Formato de placa inválido. Use 'ABC-1234' ou 'ABC1D23'.");
        }
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public String toString() {
        return "Veiculo{" +
               "placa='" + placa + '\'' +
               ", marca='" + marca + '\'' +
               ", modelo='" + modelo + '\'' +
               ", ano=" + ano +
               ", disponivel=" + disponivel +
               '}';
    }
}
