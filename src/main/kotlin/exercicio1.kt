fun main() {
    headerExercicio(1)

    val listaCursos: MutableList<String> = mutableListOf(
        "Sistemas para Dispositivos Móveis", "Análise e Desevolvimento de Sistemas"
    )
    listaCursos.add("Técnico em Informática para Internet")
    listaCursos.add("Manutenção de Aeronaves")
    listaCursos.add("Técnico em Células")
    listaCursos.add("Processos Gerenciais")

    listaCursos.filter { it.contains("Sistema") }.forEachIndexed { index, curso -> println("$index - $curso") }
}