fun headerExercicio(numero: Int) = println("\n-------------------- Exercício ${numero} --------------------")

fun cat(i: String, j: String): String = "${i}${j}"
fun soma(i: Int, j: Int) = i + j
fun multiplica(i: Int, j: Int): Int = i * j
fun raizQuadrada(numero: Int): Int {
    for (n in 1..numero) {
        if (n * n == numero)
            return n
    }
    return -1
}
