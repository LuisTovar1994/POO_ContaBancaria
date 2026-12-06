# POO Conta Bancaria

Projeto desenvolvido em Kotlin para praticar conceitos de Programacao Orientada a Objetos em um modelo bancario simples.

O programa representa clientes, contas bancarias e operacoes basicas como deposito, saque, transferencia e consulta de saldo.

## Funcionalidades

- Cadastro de clientes com nome, CPF, telefone e data de nascimento
- Validacao do CPF para aceitar exatamente 11 digitos
- Criacao de contas correntes e contas poupanca
- Deposito com validacao do valor
- Saque com limite de saldo disponivel
- Transferencia entre contas diferentes
- Consulta dos dados do titular e da conta
- Geracao de texto com os dados do extrato
- Aplicacao de rendimento na conta poupanca
- Excecao propria para saldo insuficiente

## Conceitos de POO utilizados

- **Abstracao:** a classe `Conta` define a estrutura comum das contas
- **Heranca:** `ContaCorrente` e `ContaPoupanca` herdam de `Conta`
- **Polimorfismo:** as subclasses fornecem o proprio `saldoDisponivel`
- **Encapsulamento:** propriedades sensiveis usam setters privados ou protegidos
- **Interface:** `Extrato` determina que contas possam gerar um extrato
- **Heranca de pessoa:** `Cliente` especializa a classe aberta `Pessoa`
- **Excecoes:** `SaldoInsuficienteException` representa saque acima do valor permitido

## Tipos de conta

### Conta Corrente

- Possui um limite, que comeca em `R$ 500,00`
- O saldo disponivel corresponde ao saldo da conta mais o limite
- Permite atualizar o limite para outro valor maior ou igual a zero

### Conta Poupanca

- Nao possui limite
- O saldo disponivel corresponde ao saldo atual
- Possui uma taxa de rendimento inicial de `0,5%`
- O rendimento pode ser aplicado por meio de `aplicarRendimento()`

## Estrutura do projeto

```text
src/main/kotlin/br/com/banco/
├── main.kt
├── Person/
│   ├── Pessoa.kt
│   └── Cliente.kt
└── Account/
    ├── AccountsTypes/
    │   ├── Conta.kt
    │   ├── ContaCorrente.kt
    │   ├── ContaPoupanca.kt
    │   └── Extrato.kt
    └── Exceptions/
        └── SaldoInsuficienteException.kt
```

## Tecnologias

- Kotlin `2.4.20`
- Gradle `9.6`
- Java/JVM Toolchain `21`
- JUnit Platform para testes, configurado no build Gradle

## Como executar

Requisitos:

- JDK 21
- IntelliJ IDEA ou outra IDE com suporte a Gradle e Kotlin

A classe de entrada se encontra em:

```text
src/main/kotlin/br/com/banco/main.kt
```

Execute a funcao `main()` pela IDE.

Para compilar o projeto pelo terminal no Windows:

```powershell
.\gradlew.bat classes
```

Para executar os testes:

```powershell
.\gradlew.bat test
```

## Exemplo do projeto

No arquivo `main.kt`, o programa cria um cliente e uma conta corrente:

```kotlin
val cliente = Cliente(
    "Ana",
    "00325385049",
    "82147630258",
    "11/05/1994"
)

val conta = ContaCorrente(
    "37381-1",
    cliente,
    "Conta Corrente",
    BigDecimal.ZERO
)

conta.depositar(BigDecimal("100.00"))
conta.sacar(BigDecimal("50.00"))
conta.exibirDados()
```

O resultado exibe os dados pessoais do titular, o numero da conta, o tipo e o saldo atual.
