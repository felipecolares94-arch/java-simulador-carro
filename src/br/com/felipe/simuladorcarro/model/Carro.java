package br.com.felipe.simuladorcarro.model;

public class Carro {
    private final String modelo;

    private boolean ligado = false;

    private int marcha = 0;

    private int velocidade = 0;

    public Carro(String modelo) {
        this.modelo = modelo;
    }

    public String getModelo() {
        return this.modelo;
    }

    private boolean verificarSeLigado() {
        if (!ligado) {
            System.out.println("O carro está desligado!\n");
        }
        return ligado;
    }

    public void ligarCarro() {
        if (ligado) {
            System.out.println("O carro já está ligado!");
            return;
        }

        System.out.println("Ligando o carro...");

        try {
            Thread.sleep(1000); // Pausa de 1 segundo
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        this.ligado = true;
        System.out.println("O carro está ligado");
    }

    public void desligarCarro() {
        if (!verificarSeLigado()) {
            return;
        }
        if  (velocidade > 0 || marcha > 0) {
            System.out.println("Para desligar, pare completamente e coloque o carro em neutro.");
            return;
        }

        System.out.println("Desligando o carro...");

        try {
            Thread.sleep(1000); // Pausa de 1 segundo
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        this.ligado = false;
        System.out.println("O carro está desligado");
    }

    public void acelerarCarro() {
        if (!verificarSeLigado()) {
            return;
        }
        if (marcha == 0) {
            System.out.println("O carro está em neutro!");
            return;
        }

        int limiteMaximo;
        int limiteMinimo;

        switch (marcha) {
            case 1 -> limiteMinimo = 0;
            case 2 -> limiteMinimo = 20;
            case 3 -> limiteMinimo = 40;
            case 4 -> limiteMinimo = 60;
            case 5 -> limiteMinimo = 80;
            case 6 -> limiteMinimo = 100;
            default -> {
                System.out.println("Velocidade incompatível com marcha!");
                return;
            }
        }
        if (velocidade < limiteMinimo) {
            System.out.println("Reduza uma marcha!");
            return;
        }

        switch (marcha) {
            case 1  -> limiteMaximo = 20;
            case 2  -> limiteMaximo = 40;
            case 3  -> limiteMaximo = 60;
            case 4  -> limiteMaximo = 80;
            case 5  -> limiteMaximo = 100;
            case 6  -> limiteMaximo = 120;
            default -> limiteMaximo = 0;
        }

        if (velocidade >= limiteMaximo) {
            System.out.println("Troque de marcha!");
            return;
        }

        velocidade++;
        System.out.println(velocidade + " KM/H " + marcha + " Marcha");
    }

    public void frearCarro() {
        if (!verificarSeLigado()) {
            return;
        }
        if (velocidade == 0) {
            System.out.println("O carro está parado!");
            return;
        }
        velocidade--;
        System.out.println("Frenando o carro...");
        System.out.println("Velocidade atual: " + velocidade);
    }

    public void trocarMarchaUp() {
        if (!verificarSeLigado()) {
            return;
        }

        if (marcha >= 6 ) {
            System.out.println("Não há mais marchas");
            return;
        }

        int velocidadeNecessariaUp;
        switch (marcha) {
            case 1  -> velocidadeNecessariaUp = 20;
            case 2  -> velocidadeNecessariaUp = 40;
            case 3  -> velocidadeNecessariaUp = 60;
            case 4  -> velocidadeNecessariaUp = 80;
            case 5  -> velocidadeNecessariaUp = 100;
            default -> velocidadeNecessariaUp = 0;
        }
        if  (velocidade < velocidadeNecessariaUp) {
            System.out.println("Velocidade insuficiente pra trocar de marcha!");
            return;
        }
        marcha++;
        System.out.println("Marcha atual: " + marcha);
    }

    public void trocarMarchaDown() {
        if (!verificarSeLigado()) {
            return;
        }
        if (marcha == 0) {
            System.out.println("O carro está em neutro!");
            return;
        }
        int velocidadeNecessariaDown;
        switch (marcha) {
            case 6  -> velocidadeNecessariaDown = 100;
            case 5  -> velocidadeNecessariaDown = 80;
            case 4  -> velocidadeNecessariaDown = 60;
            case 3  -> velocidadeNecessariaDown = 40;
            case 2  -> velocidadeNecessariaDown = 20;
            case 1  -> velocidadeNecessariaDown = 0;
            default -> {
                System.out.println("Velocidade incompatível!");
                return;
            }
        }
        if (velocidade > velocidadeNecessariaDown) {
            System.out.println("Para voltar uma marcha, frene  até a velocidade ideal!");
            return;
        }
        marcha--;
        System.out.println("Marcha atual: " + marcha);
    }

    public void verificarVelocidade() {
        if (!verificarSeLigado()) {
            return;
        }
        System.out.println("Velocidade atual: " + velocidade + "KM/H");
    }

    public void virarDireita() {
        if (!verificarSeLigado()) {
            return;
        }
        if (velocidade == 0) {
            System.out.println("O carro está parado e não pode virar!");
            return;
        }
        System.out.println("Virando à direita!");
    }


    public void virarEsquerda() {
        if (!verificarSeLigado()) {
            return;
        }
        if (velocidade == 0) {
            System.out.println("O carro está parado e não pode virar!");
            return;
        }
        System.out.println("Virando à esquerda!");
    }
}