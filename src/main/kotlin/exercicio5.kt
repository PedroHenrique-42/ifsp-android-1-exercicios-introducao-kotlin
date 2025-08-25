fun processaInteiro(i: Int, f: (Int) -> Int): Int {
    return f(i)
}

fun processaInteiros(i: Int, j: Int, f: (Int, Int) -> Int): Int {
    return f(i, j)
}

fun main() {
    headerExercicio(5)
    // 1. Chamadas do primeiro passo
    println("Primeiro passo")
    println(processaInteiros(1, 2, ::soma))
    println(processaInteiros(6, 6, ::multiplica))
    println(processaInteiro(100, ::raizQuadrada))

    // 2. Chamadas do segundo passo
    println("\nSegundo passo")
    println(processaInteiros(2, 2, { a, b -> a + b }))
    println(processaInteiros(10, 10, { a, b -> a * b }))
    println(processaInteiro(100) { a ->
        for (n in 1..a) {
            if (n * n == a)
                return@processaInteiro n
        }
        return@processaInteiro -1
    })
}