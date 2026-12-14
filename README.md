# 🚗 Simulador de Carro em Java

Projeto desenvolvido durante meus estudos de Java e Programação Orientada a Objetos.

O objetivo é criar uma aplicação de console que simula o funcionamento básico de um carro, permitindo que o usuário controle suas principais operações por meio de um menu interativo.

## ⚙️ Funcionalidades

- Ligar e desligar o veículo.
- Acelerar e frear.
- Consultar a velocidade atual.
- Aumentar e reduzir marchas.
- Simular conversões para a direita e para a esquerda.
- Validar operações de acordo com o estado atual do veículo.

## 🚦 Regras de velocidade e marchas

O simulador trabalha com seis marchas, cada uma com uma faixa de velocidade definida.

| Marcha | Velocidade mínima | Velocidade máxima |
|:---:|:---:|:---:|
| Neutro | 0 km/h | 0 km/h |
| 1ª | 0 km/h | 20 km/h |
| 2ª | 20 km/h | 40 km/h |
| 3ª | 40 km/h | 60 km/h |
| 4ª | 60 km/h | 80 km/h |
| 5ª | 80 km/h | 100 km/h |
| 6ª | 100 km/h | 120 km/h |

### Regras de funcionamento

- O veículo inicia desligado, em ponto morto e com velocidade zero.
- Não é possível acelerar com o veículo desligado ou em neutro.
- Cada marcha possui um limite máximo de velocidade.
- Ao atingir o limite máximo, é necessário aumentar a marcha para continuar acelerando.
- Ao reduzir a velocidade abaixo da faixa mínima da marcha, é necessário reduzir a marcha antes de acelerar novamente.
- Para desligar o veículo, é necessário estar completamente parado e em neutro.
- Não é possível realizar conversões com o veículo parado.

**Observação:** as faixas de velocidade são simplificações utilizadas para fins didáticos e não representam precisamente o funcionamento de um câmbio automotivo real.

## 🛠️ Tecnologias utilizadas

- Java
- Programação Orientada a Objetos
- IntelliJ IDEA

## 📚 Conceitos praticados

Durante o desenvolvimento, foram trabalhados conceitos fundamentais da linguagem Java:

- Classes e objetos.
- Atributos e métodos.
- Encapsulamento.
- Construtores.
- Estruturas condicionais.
- Estruturas de repetição.
- Switch expressions.
- Tratamento de exceções.
- Organização de pacotes.

## ▶️ Como executar

1. Clone este repositório.
2. Abra o projeto em uma IDE compatível com Java.
3. Execute a classe `Main.java`.
4. Informe o modelo do veículo.
5. Utilize o menu apresentado no terminal para interagir com o simulador.

## 🎓 Sobre o projeto

Este é um projeto acadêmico e educacional, desenvolvido como parte do meu processo de aprendizado em Java.

O código está em constante evolução, e o objetivo é praticar lógica de programação, orientação a objetos e boas práticas de desenvolvimento.