package br.com.fiapride.model;

// Representa um veículo da frota FiapRide
public class Veiculo {

    private String proprietario;
    private String placa;
    private double gasolina;

    // Construtor - cria veículo com tanque vazio
    public Veiculo(String proprietario, String placa) {
        this.proprietario = proprietario;
        this.placa = placa;
        this.gasolina = 0;
    }

    // Getters
    public String getProprietario() {
        return proprietario;
    }

    public String getPlaca() {
        return placa;
    }

    public double getGasolina() {
        return gasolina;
    }

    // Setters privados
    private void setProprietario(String proprietario) {
        this.proprietario = proprietario;
    }

    private void setPlaca(String placa) {
        this.placa = placa;
    }

    private void setGasolina(double gasolina) {
        this.gasolina = gasolina;
    }

    // Transfere o veiculo para outro dono
    public void transferirPropriedade(String novoProprietario) {
        if (novoProprietario != null && !novoProprietario.trim().isEmpty()) {
            setProprietario(novoProprietario);
        }
    }

    // Troca a placa do veiculo
    public void trocarPlaca(String novaPlaca) {
        if (novaPlaca != null && !novaPlaca.trim().isEmpty()) {
            setPlaca(novaPlaca);
        }
    }

    // Adiciona combustivel ao tanque
    public void abastecerTanque(double litros) {
        if (litros > 0) {
            setGasolina(this.gasolina + litros);
        }
    }

    // Gasta combustivel do tanque
    public void consumirCombustivel(double litros) {
        if (litros > 0 && litros <= this.gasolina) {
            setGasolina(this.gasolina - litros);
        }
    }
}