package com.locadora;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe principal para demonstrar o funcionamento do sistema da locadora.
 * Realiza o cadastro de clientes e veículos, cria contratos de locação
 * e exibe informações sobre o estado atual do sistema.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("### Início da Simulação da Locadora ###\n");

        // 1. Cadastrar Clientes
        Cliente cliente1 = new Cliente("João Silva", "123.456.789-00", "Rua A, 123", "11987654321");
        Cliente cliente2 = new Cliente("Maria Souza", "987.654.321-99", "Avenida B, 456", "21912345678");
        System.out.println("--- Clientes Cadastrados ---");
        System.out.println(cliente1);
        System.out.println(cliente2);
        System.out.println();

        // 2. Cadastrar Veículos de cada tipo
        List<Veiculo> frota = new ArrayList<>();
        frota.add(new Carro("ABC-1234", "Fiat", "Mobi", 2022, 4));
        frota.add(new Carro("BRA2E19", "Hyundai", "HB20", 2023, 4));
        frota.add(new Moto("DEF-5678", "Honda", "Biz", 2021, 125));
        frota.add(new Utilitario("GHI-9012", "Fiat", "Fiorino", 2022, 750));

        System.out.println("--- Frota Inicial de Veículos ---");
        frota.forEach(System.out::println);
        System.out.println();

        // 3. Criar Contratos de Locação
        System.out.println("--- Criando Contratos de Locação ---");
        try {
            LocalDate hoje = LocalDate.now();
            ContratoLocacao contrato1 = new ContratoLocacao(cliente1, frota.get(0), hoje, hoje.plusDays(5));
            System.out.println("Contrato 1 criado com sucesso!");
            System.out.println(contrato1.emitirContrato());

            ContratoLocacao contrato2 = new ContratoLocacao(cliente2, frota.get(2), hoje.plusDays(1), hoje.plusDays(10));
            System.out.println("\nContrato 2 criado com sucesso!");
            System.out.println(contrato2.emitirContrato());

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.err.println("Erro ao criar contrato: " + e.getMessage());
        }
        System.out.println();

        // 4. Exibir Veículos Disponíveis
        System.out.println("--- Verificando Veículos Disponíveis ---");
        List<Veiculo> disponiveis = frota.stream()
                                         .filter(Veiculo::isDisponivel)
                                         .collect(Collectors.toList());

        if (disponiveis.isEmpty()) {
            System.out.println("Nenhum veículo disponível no momento.");
        } else {
            System.out.println("Veículos disponíveis para locação:");
            disponiveis.forEach(v -> System.out.println("- " + v.getMarca() + " " + v.getModelo() + " (Placa: " + v.getPlaca() + ")"));
        }
        System.out.println();


        // 5. Exibir Contratos Ativos
        System.out.println("--- Contratos de Locação Ativos ---");
        List<ContratoLocacao> ativos = ContratoLocacao.getContratosAtivos();
        if (ativos.isEmpty()) {
            System.out.println("Nenhum contrato ativo no momento.");
        } else {
            ativos.forEach(c -> System.out.println("- Contrato ID: " + c.getId() + ", Cliente: " + c.getCliente().getNome() + ", Veículo: " + c.getVeiculo().getPlaca()));
        }
        System.out.println();

        // 6. Testar Validação: Tentar alugar um veículo já locado
        System.out.println("--- Testando Validação de Disponibilidade ---");
        try {
            System.out.println("Tentando alugar o veículo de placa " + frota.get(0).getPlaca() + " novamente...");
            new ContratoLocacao(cliente2, frota.get(0), LocalDate.now(), LocalDate.now().plusDays(3));
        } catch (IllegalStateException e) {
            System.err.println("Falha esperada: " + e.getMessage());
        }
        System.out.println();

        // 7. Finalizar um contrato e verificar a disponibilidade
        System.out.println("--- Finalizando um Contrato ---");
        if (!ativos.isEmpty()) {
            ContratoLocacao primeiroContrato = ativos.get(0);
            primeiroContrato.finalizarContrato();
            System.out.println("Veículo " + primeiroContrato.getVeiculo().getPlaca() + " está disponível? " + primeiroContrato.getVeiculo().isDisponivel());
        }

        System.out.println("\n### Simulação da Locadora Finalizada ###");
    }
}
