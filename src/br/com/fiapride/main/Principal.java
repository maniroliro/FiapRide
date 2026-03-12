package br.com.fiapride.main;

import br.com.fiapride.model.Veiculo;

public class Principal {

    public static void main(String[] args) {

        Veiculo veiculo1 = new Veiculo("Carlos", "ABC-1234");

        veiculo1.abastecerTanque(50);
        veiculo1.consumirCombustivel(20);

        System.out.println("Informações do Veículo:");
        System.out.println("Proprietário: " + veiculo1.getProprietario());
        System.out.println("Placa: " + veiculo1.getPlaca());
        System.out.println("Gasolina: " + veiculo1.getGasolina() + " litros");

        System.out.println("\nTransferindo propriedade:");
        veiculo1.transferirPropriedade("Maria");
        System.out.println("Novo proprietário: " + veiculo1.getProprietario());

        System.out.println("\nTrocando placa");
        veiculo1.trocarPlaca("XYZ-9999");
        System.out.println("Nova placa: " + veiculo1.getPlaca());
    }
}