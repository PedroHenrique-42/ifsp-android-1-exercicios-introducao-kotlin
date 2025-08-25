fun foo(a: Int, b: Int, processa: (i: Int, j: Int) -> Int) = processa(a, b)
fun bar(a: String, b: String, processa: (i: String, j: String) -> String) = processa(a, b)

fun main() {
    headerExercicio(3)

    println(foo(10, 20, ::soma))
    println(bar("Ped", "ro", ::cat))
}