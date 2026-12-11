# Sistema de Estacionamento em Java

Aplicação de console desenvolvida em **Java** para simular o cálculo de permanência e cobrança de um estacionamento.

## Como funciona

1. **Entrada de dados:** o programa solicita pelo terminal o horário de entrada e o horário de saída do veículo (em horas inteiras, de `0` a `23`).
2. **Validação:** caso algum horário informado esteja fora do intervalo permitido (`< 0` ou `> 23`), um laço `while` exibe uma mensagem de aviso e pede os horários novamente até que valores válidos sejam digitados.
3. **Cálculo:** o sistema calcula o tempo total estacionado (`horaSaida - horaEntrada`) e multiplica pela tarifa fixa de **R$ 5,00 por hora** (`VALOR_HORA = 5`).
4. **Saída:** exibe no console o total de horas estacionadas e o valor final a pagar.

## Tecnologias utilizadas

- **Java** (JDK 17 ou superior recomendado)
- `java.util.Scanner` para leitura de dados no terminal

## Como executar

1. Clone este repositório ou baixe o arquivo `SistemaEstacionamento.java`.
2. Abra o terminal na pasta onde está o arquivo e compile o código:
   ```bash
   javac SistemaEstacionamento.java

   

