fun <T> xpto(a: T, b: T, processa: (i: T, j: T) -> T) = processa(a, b)

fun main() {
    headerExercicio(4)

    println(xpto(2, 3, ::soma))
    println(xpto("Jo", "ão", ::cat))
}