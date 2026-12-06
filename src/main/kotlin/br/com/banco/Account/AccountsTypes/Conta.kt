package br.com.banco.Account.AccountsTypes

import br.com.banco.Account.Exceptions.SaldoInsuficienteException
import br.com.banco.Person.Cliente
import java.math.BigDecimal
import java.util.Locale

// construtor primario ()
// valores quando o objeto é criado
abstract class Conta(
    val numeroConta: String,
    val titular: Cliente
) : Extrato { // <-- 1. Coloca ": Extrato" aqui, depois do ")" e antes do "{"

    abstract val tipo: String
    abstract val saldoDisponivel: BigDecimal

    var saldo: BigDecimal = BigDecimal.ZERO
        protected set

    init {
        require(numeroConta.isNotBlank()) {
            "O número da conta não pode estar vazio ou em branco"
        }
    }

    open fun exibirDados() {
        println(
            "--- Dados do Titular ---\n" +
                    "Nome: ${titular.nome}\n" +
                    "CPF: ${titular.cpf}\n" +
                    "Telefone: ${titular.telefone}\n" +
                    "Data Nascimento: ${titular.dataNascimento}"
        )

        println(
            "--- Dados da Conta ---\n" +
                    "Número da Conta: $numeroConta\n" +
                    "Tipo: $tipo\n" +
                    "Saldo: R$ $saldoDisponivel\n"
        )
    }

    private fun validarValor(valor: BigDecimal) {
        require(valor > BigDecimal.ZERO) {
            "O valor deve ser maior que zero"
        }
        require(valor.stripTrailingZeros().scale() <= 2) {
            "O valor deve ter no máximo 2 casas decimais"
        }
    }

    fun depositar(valor: BigDecimal) {
        validarValor(valor)
        saldo = saldo.add(valor)
    }

    fun sacar(valor: BigDecimal) {
        validarValor(valor)
        if (valor > saldoDisponivel) {
            throw SaldoInsuficienteException("Saldo indisponivel para o saque")
        }
        saldo = saldo.subtract(valor)
    }

    fun transferir(destino: Conta, valor: BigDecimal) {
        require(this !== destino) {
            "Não é possível transferir para a mesma conta"
        }
        sacar(valor)
        destino.depositar(valor)
    }

    // <-- 2. Coloca formatarMoeda e gerarExtrato aqui dentro da classe Conta:
    private fun formatarMoeda(valor: BigDecimal): String {
        return String.format(Locale("pt", "BR"), "%,.2f", valor)
    }

    override fun gerarExtrato(): String {
        return """
            $tipo nº $numeroConta
            Titular: ${titular.nome}
            Saldo: R$ ${formatarMoeda(saldo)}
            Saldo disponível: R$ ${formatarMoeda(saldoDisponivel)}
        """.trimIndent()
    }

} // <-- fecha a classe Conta