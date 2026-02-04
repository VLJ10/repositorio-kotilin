//fun main() {
//    println("Hello World!")
//}

// comentarios


/**
 *
 *
 */

//fun main ( ) {
//    val idade = 20
//
//    println("Parabéns! Amanhã você faz ${idade +1} anos!")
//}


//fun main ( ) {
//    val texto = """
//        Mussum Ipsum, cacilds vidis litro abertis.  Praesent malesuada urna nisi, quis volutpat erat hendrerit non.
//        Nam vulputate dapibus. In elementis mé pra quem é amistosis quis leo. Pellentesque nec nulla ligula.
//        Donec gravida turpis a vulputate ultricies. Manduma pindureta quium dia nois paga.
//    """.trimIndent()
//
//    println(texto)
//}

//fun main ( ) {
//    val letra = 'V'
//
//    println("O Nome Vinicius Começa com a letra $letra")
//}

//fun main ( ) {
//    val acesso = false
//    val diretor = true
//
//    println(acesso.or(diretor))
//
//}

//fun main ( ) {
//    val populacao = 1_000_000_000L
//
//    println(populacao)
//}

//fun main ( ) {
//    val peso = 56.8F
//
//    println(populacao)
//}

//fun main ( ) {
//    val altura = 1.75
//
//    println(altura)
//}


//fun main ( ) {
//    val x = 10
//    val y: Double = x
//    val z: Double = x.toDouble()
//
//}

//fun main ( ) {
//    val x = 100_000_000_013L
//    val y = 3.12
//    val z = x * y
//
//    println(z)
//}

//fun main ( ) {
//    val idade = 17
//    var mensagem = if (idade >= 18) {
//            "Você é maior de idade"
//        } else {
//
//            println("Ops!")
//            "Você é menor de idade"
//        }
//
//
//
//    println(mensagem)
//}

/*
fun main ( ) {
    val casosdefamilha = 9

    when (casosdefamilha) {
        9, 10 -> {
            println("Parabens!!")
            println("Você foi aprovado!")
        }
        7, 8 -> {println("Muito Bom")}
        6 -> {println("Bom")}
        else ->  println("Reprovado!")

    }
}

 fun main ( ) {
    val casosdefamilha = 9

    when (casosdefamilha) {
        9, 10 -> {
            println("Parabens!!")
            println("Você foi aprovado!")
        }
        7, 8 -> {println("Muito Bom")}
        6 -> {println("Bom")}
        else ->  println("Reprovado!")

    }
}

fun main ( ) {
    val nota = 9

    val mensagem = when (nota) {
            9, 10 -> "Você foi aprovado!"
            7, 8 -> "Muito Bom"
            6 -> "Bom"
            else -> "Reprovado!"

    }

    println(mensagem)
}


fun main ( ) {
    val nota = 8

    val mensagem = when {
        nota > 10 -> "A nota não pode passar de 10"
        nota >= 9 -> "Você foi aprovado!"
        nota >= 7 -> "Muito Bom"
        nota == 6 -> "Bom"
        else -> "Reprovado!"

    }

    println(mensagem)
}



fun main ( ) {
    var texto: String? = "Vinicius"

    println(texto?.length)

    texto = null

    println(texto?.length)



}

fun main ( ) {
    var numero = arrayOf(1,2,3,4,5)
    println(numero[1])

    numero[2] = 22
    println(numero[2])
    println(numero.size)

}

fun main ( ) {
    var frutas = listOf("Uva", "Maçã", 2, "Uva")

    println(frutas)
    println(frutas[1])
    //frutas[1] = "Melão"
    //frutas.add("limão")
    println(frutas.contains("Uva"))
}

fun main ( ) {
    var carros = mutableListOf("camaro", "Camaro")

    println(carros)
    println(carros[1])
    carros[1] = "Gol"
    carros.add("Agera Rs")
    carros.removeAt(0)
    println()
}

fun main ( ) {
    var cores = setOf("Azul", "Amarelo", "Vermelho", 2)

    println(cores)
    println(cores.elementAt(5))
}

fun main ( ) {
    var cores = mutableSetOf("Azul", "Amarelo", "Vermelho", 2)

    println(cores)
    cores.add("Verde")
    println(cores)
    cores.remove("Verde")
    println(cores)
}

fun main ( ) {
    var produto = mapOf(
        "Rx 9060" to "Placa de Video",
        "Rtx 4060" to "Placa de Video",
        "Intel Arc b580" to "Placa de Video",
        "A34" to "Celular")

    println(produto["A34"])

}

fun main ( ) {
    var produto = mutableMapOf(
        "Rx 9060" to "Placa de Video",
        "Rtx 4060" to "Placa de Video",
        "Intel Arc b580" to "Placa de Video",
        "A34" to "Celular")

    println(produto)
    println(produto["A34"])

    produto["Rtx 4060"] = "Rtx 4070"

    produto["K12"] = "Celular"
    produto.remove("K12")
    println(produto)

}

fun main ( ) {
    var i = 0
    while (i < 10) {
        println("saBOR Energetico $i")
        i++
    }
}


fun main ( ) {
    for (i in 0 ..  90 step 9) {
        println("saBOR Energetico $i")
    }
}

fun main ( ) {
    var carros = listOf("Camaro", "Mustang", "Charger")

    for (i in carros) {
        println("saBOR $i")
        //println("Carro ${carros[i]}")
    }
}
r
fun main ( ) {
    var carros = listOf("Camaro", "Mustang", "Charger")

    for (i in carros.indices) {
        println("saBOR $i")
        //println("Carro ${carros[i]}")
    }
}

fun main ( ) {
    var carros = listOf("Camaro", "Mustang", "Charger")

    for ((indece, carro) in carros.withIndex()) {
        println("saBOR $indece")
        println("saBOR $carro")
        //println("Carro ${carros[i]}")
    }
}
Outra maneira de fazer
fun main () {
    val intervalo = "a" .. "z"
}

fun main () {
    val intervalo  = 1 ..   10 step 2

    for (i in intervalo) {
        println(i)
    }

}
fun main () {
    val carros  = listOf("Palio", "Celta", "Opala", "Onix", "Uno")

    for ((index, carro) in carros.withIndex()) {
        println("O modelo $carro está na posição $index")
    }

}

fun main () {
    mandaSalve("Vinicius", "blz")

}

fun mandaSalve (nome: String, saudacao: String) {
    println("Salve $nome! $saudacao")
}

fun parabens (nome: String, idade: Int) {
    println("Parabéns $nome! pelos $idade anos de vida!!")
}


fun main () {
    val result = soma (10, 6)
    println(result)

}

fun soma (a: Int, b: Int) = a + b

fun parabens (nome: String, idade: Int) {
    println("Parabéns $nome! pelos $idade anos de vida!!")
}

fun main () {
    val soma: (a: Int, b: Int) -> Double = { x, y -> (x + y).toDouble() }

    val result = soma(3, 5)

    println(result)
}
 */


