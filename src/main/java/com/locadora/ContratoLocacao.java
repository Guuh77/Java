package com.locadora;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Gerencia os contratos de locação de veículos.
 * Esta classe é responsável por criar, validar e calcular os valores
 * dos contratos, associando um cliente a um veículo por um período determinado.
 * Também garante que um veículo não seja locado mais de uma vez ao mesmo tempo.
 */
public class ContratoLocacao {

    private static final List<ContratoLocacao> contratosAtivos = new ArrayList<>();
    private static int proximoId = 1;

    private int id;
    private Cliente cliente;
    private Veiculo veiculo;
    private LocalDate dataInicio;
    private LocalDate dataTermino;
    private double valorTotal;

    /**
     * Construtor para criar um novo contrato de locação.
     *
     * @param cliente O cliente que está alugando o veículo.
     * @param veiculo O veículo a ser alugado.
     * @param dataInicio A data de início da locação.
     * @param dataTermino A data de término da locação.
     */
    public ContratoLocacao(Cliente cliente, Veiculo veiculo, LocalDate dataInicio, LocalDate dataTermino) {
        // Validação 1: O veículo deve estar disponível
        if (!veiculo.isDisponivel()) {
            throw new IllegalStateException("O veículo com placa " + veiculo.getPlaca() + " não está disponível.");
        }

        // Validação 2: A data de término não pode ser anterior à data de início
        if (dataTermino.isBefore(dataInicio)) {
            throw new IllegalArgumentException("A data de término não pode ser anterior à data de início.");
        }

        this.id = proximoId++;
        this.cliente = cliente;
        this.veiculo = veiculo;
        this.dataInicio = dataInicio;
        this.dataTermino = dataTermino;
        this.valorTotal = calcularValorTotal();

        // Atualiza o status do veículo e adiciona o contrato à lista de ativos
        this.veiculo.setDisponivel(false);
        contratosAtivos.add(this);
    }

    /**
     * Calcula o valor total da locação.
     * O cálculo é baseado na tarifa diária do veículo e no número de dias de locação.
     * @return O valor total calculado para o contrato.
     */
    public double calcularValorTotal() {
        long dias = ChronoUnit.DAYS.between(dataInicio, dataTermino);
        if (dias == 0) {
            dias = 1; // Mínimo de 1 dia de locação
        }
        return dias * veiculo.calcularTarifaDiaria();
    }

    /**
     * Finaliza um contrato de locação, tornando o veículo disponível novamente.
     */
    public void finalizarContrato() {
        this.veiculo.setDisponivel(true);
        contratosAtivos.remove(this);
        System.out.println("Contrato " + this.id + " finalizado. Veículo " + veiculo.getPlaca() + " agora está disponível.");
    }

    /**
     * Gera uma representação em string do contrato para exibição.
     * @return Uma string formatada com os detalhes do contrato.
     */
    public String emitirContrato() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "========================================\n" +
               "           CONTRATO DE LOCAÇÃO\n" +
               "========================================\n" +
               "ID do Contrato: " + id + "\n" +
               "Cliente: " + cliente.getNome() + " (CPF/CNPJ: " + cliente.getCpfCnpj() + ")\n" +
               "Veículo: " + veiculo.getMarca() + " " + veiculo.getModelo() + " (Placa: " + veiculo.getPlaca() + ")\n" +
               "Tipo: " + veiculo.getClass().getSimpleName() + "\n" +
               "Data de Início: " + dataInicio.format(formatter) + "\n" +
               "Data de Término: " + dataTermino.format(formatter) + "\n" +
               "Valor Total: R$ " + String.format("%.2f", valorTotal) + "\n" +
               "========================================";
    }

    // Getters
    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataTermino() {
        return dataTermino;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public static List<ContratoLocacao> getContratosAtivos() {
        return new ArrayList<>(contratosAtivos); // Retorna uma cópia para proteger a lista original
    }
}
