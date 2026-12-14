package br.com.felipe.simuladorcarro;

import br.com.felipe.simuladorcarro.model.Carro;

import java.util.Scanner;

public class Main {
    private final static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Digite o modelo do carro: ");
        String modelo = scanner.nextLine();

        Carro carro = new Carro(modelo);

        System.out.println("Bem vindo ao seu carro: " + carro.getModelo());

        var opcao = -1;
        do {
            System.out.println("=====Menu===== ");
            System.out.println("1 - Ligar carro");
            System.out.println("2 - Desligar carro");
            System.out.println("3 - Acelerar carro");
            System.out.println("4 - Frear carro");
            System.out.println("5 - Virar para direita");
            System.out.println("6 - Virar para esquerda");
            System.out.println("7 - Verificar velocidade do carro");
            System.out.println("8 - Aumentar marcha");
            System.out.println("9 - Reduzir marcha");
            System.out.println("0 - Sair");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1  -> carro.ligarCarro();
                case 2  -> carro.desligarCarro();
                case 3  -> carro.acelerarCarro();
                case 4  -> carro.frearCarro();
                case 5  -> carro.virarDireita();
                case 6  -> carro.virarEsquerda();
                case 7  -> carro.verificarVelocidade();
                case 8  -> carro.trocarMarchaUp();
                case 9 -> carro.trocarMarchaDown();
                case 0  -> System.out.println("Encerrando o programa...");
                default -> System.out.println("Opção inválida!");
            }
        }
        while (opcao != 0);
        scanner.close();
    }
}