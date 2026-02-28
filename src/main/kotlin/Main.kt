data class Contato(
    val nome: String,
    val endereco: String,
    val telefone: String,
)

class Agenda {
    private val contatos = mutableListOf<Contato>()

    fun adicionar(contato: Contato) {
        contatos.add(contato)
    }

    fun listar(): List<Contato> = contatos.toList()

    fun buscarPorNome(nome: String): List<Contato> =
        contatos.filter { it.nome.contains(nome, ignoreCase = true) }

    fun removerPorNome(nome: String): Boolean {
        val removidos = contatos.removeAll { it.nome.equals(nome, ignoreCase = true) }
        return removidos
    }
}

fun main() {
    val agenda = Agenda()

    while (true) {
        exibirMenu()
        when (readln().trim()) {
            "1" -> cadastrarContato(agenda)
            "2" -> listarContatos(agenda)
            "3" -> buscarContato(agenda)
            "4" -> removerContato(agenda)
            "0" -> {
                println("Até logo!")
                return
            }
            else -> println("Opção inválida. Tente novamente.")
        }

        println()
    }
}

fun exibirMenu() {
    println("=== Agenda de Contatos ===")
    println("1 - Adicionar contato")
    println("2 - Listar contatos")
    println("3 - Buscar por nome")
    println("4 - Remover por nome")
    println("0 - Sair")
    print("Escolha uma opção: ")
}

fun cadastrarContato(agenda: Agenda) {
    print("Nome: ")
    val nome = readln().trim()
    print("Endereço: ")
    val endereco = readln().trim()
    print("Telefone: ")
    val telefone = readln().trim()

    if (nome.isBlank() || endereco.isBlank() || telefone.isBlank()) {
        println("Todos os campos são obrigatórios.")
        return
    }

    agenda.adicionar(Contato(nome, endereco, telefone))
    println("Contato adicionado com sucesso!")
}

fun listarContatos(agenda: Agenda) {
    val contatos = agenda.listar()
    if (contatos.isEmpty()) {
        println("Nenhum contato cadastrado.")
        return
    }

    println("--- Contatos ---")
    contatos.forEachIndexed { index, contato ->
        println("${index + 1}. Nome: ${contato.nome}")
        println("   Endereço: ${contato.endereco}")
        println("   Telefone: ${contato.telefone}")
    }
}

fun buscarContato(agenda: Agenda) {
    print("Digite o nome para busca: ")
    val termo = readln().trim()
    if (termo.isBlank()) {
        println("Informe um nome para busca.")
        return
    }

    val resultados = agenda.buscarPorNome(termo)
    if (resultados.isEmpty()) {
        println("Nenhum contato encontrado para '$termo'.")
        return
    }

    println("Encontrados ${resultados.size} contato(s):")
    resultados.forEach {
        println("- ${it.nome} | ${it.endereco} | ${it.telefone}")
    }
}

fun removerContato(agenda: Agenda) {
    print("Digite o nome exato para remover: ")
    val nome = readln().trim()
    if (nome.isBlank()) {
        println("Informe um nome válido.")
        return
    }

    val removido = agenda.removerPorNome(nome)
    if (removido) {
        println("Contato(s) removido(s) com sucesso.")
    } else {
        println("Nenhum contato com o nome '$nome' foi encontrado.")
    }
}
