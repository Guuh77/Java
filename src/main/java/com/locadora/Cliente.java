package com.locadora;

/**
 * Representa um cliente da locadora.
 * Contém informações pessoais e de contato.
 * As validações garantem a consistência dos dados.
 */
public class Cliente {

    private String nome;
    private String cpfCnpj;
    private String endereco;
    private String telefone;

    /**
     * Construtor para inicializar um objeto Cliente.
     *
     * @param nome O nome do cliente.
     * @param cpfCnpj O CPF ou CNPJ do cliente.
     * @param endereco O endereço do cliente.
     * @param telefone O telefone de contato do cliente.
     */
    public Cliente(String nome, String cpfCnpj, String endereco, String telefone) {
        this.nome = nome;
        this.setCpfCnpj(cpfCnpj); // Usa o setter para validação
        this.endereco = endereco;
        this.telefone = telefone;
    }

    // Getters e Setters com validações básicas

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        }
        this.nome = nome;
    }

    public String getCpfCnpj() {
        return cpfCnpj;
    }

    /**
     * Define o CPF ou CNPJ do cliente com uma validação simples.
     * @param cpfCnpj O CPF ou CNPJ a ser definido.
     */
    public void setCpfCnpj(String cpfCnpj) {
        if (cpfCnpj == null || cpfCnpj.trim().isEmpty()) {
            throw new IllegalArgumentException("CPF/CNPJ não pode ser vazio.");
        }
        // Uma validação mais robusta poderia verificar o formato de CPF/CNPJ.
        this.cpfCnpj = cpfCnpj;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    @Override
    public String toString() {
        return "Cliente{" +
               "nome='" + nome + '\'' +
               ", cpfCnpj='" + cpfCnpj + '\'' +
               '}';
    }
}
