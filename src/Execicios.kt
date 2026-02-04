fun main () {

    //tipoNum(2)
    //faixaIdade(-76)
    //tabuada(10)

    val numeros = intArrayOf(4, 7, 80, 2, 31)
    //somaArray(numeros)
    // encontrarMaiorNum(numeros)

    //contagemReg(45)
    //somaPar(numeros)
    //dobro(1000)
    //mediaNota(10.0F, 12.5F, 10.0F)
    //temperatura(31.0F)
    //restoDiv2()
}

// função 1
fun restoDiv(a: Int) {

    if (a % 2 == 0) {
        println("O numero $a é par")
    } else {
        println("O numero $a é impar")
    }


}

 /*Exemplo diferente
fun restoDiv2() {
    println("Digite um numero")
    val numero = readln().toInt()

     if (numero % 2 == 0) {
         println("O numero $numero é par")
     } else {
         println("O numero $numero é impar")
     }

}
  */


//Função 2

fun tipoNum(a: Int) {

    val mesage = when {
        a > 0 -> "O numero $a é positivo"
        a < 0 -> "O numero $a é negativo"
        a == 0 -> "O numero é $a"
        else -> "Você não digitou um numero!!"

    }

    println(mesage)
}

//Função 3
fun faixaIdade(idade: Int) {

//    val mesage = when {
//        idade in 0 .. 11 -> "$idade anos é idade de Criança"
//        idade in 12 .. 17 -> "$idade anos é idade de Adolescente"
//        idade in 18 .. 59 -> "$idade anos é idade de Adulto"
//        idade > 59 -> "$idade anos é idade de idoso"
//        else -> "$idade não é permitido"
//    }
    val mesage = when (idade) {
        in 0 .. 11 -> "$idade anos é idade de Criança"
        in 12 .. 17 -> "$idade anos é idade de Adolescente"
        in 18 .. 59 -> "$idade anos é idade de Adulto"
        else -> if (idade > 59) {"Idade de Idoso"} else {"Idade Invalida"}
    }


    println(mesage)
}

//Função 4
fun tabuada(a: Int) {
    var i = 0

//    while (i < 11) {
//        var resultado = a * i
//
//        println("$a X $i = $resultado")
//        i++
//    }
    for (multiplicador in 1.. 10){
        println("$a X $multiplicador = ${a * multiplicador}")
    }
}

//Função 5
fun somaArray(array: IntArray) {
    var soma = 0
   for (numero in array) {
       soma += numero
   }
    println("O Resultado é $soma")
}

//Função 6
fun encontrarMaiorNum (array: IntArray) {
    var maiorNumero = array[0]

    for (numero in 1 until array.size) {
        if (array[numero] > maiorNumero) {
            maiorNumero = array[numero]
        }
    }
    println("O maior numero do Array é $maiorNumero")
}

//Função 7
fun contagemReg (num: Int) {
    val intevalo = num downTo  0

    for (i in intevalo) {
        println(i)
    }
}

// Funcão 8
fun somaPar (array: IntArray) {
    var soma = 0
    for (i in array) {

        if (i % 2 == 0) {
            soma += i
        }

    }
    println(soma)
}

// Função 9
fun dobro (a: Int) {
    var soma = a * 2
    println(soma)
}

// Função 10
fun mediaNota (nota1: Float, nota2: Float, nota3: Float) {
    var media = (nota1 + nota2 + nota3) / 3

    var message = when {
        media > 10.0 -> "A media n pode passar de 10.0"
        media in 9.0 .. 10.0 -> "Parabéns Sua media é $media. Você foi exelente!!"
        media in 7.0 .. 8.9 -> "Parabéns Sua media é $media. Você foi muito bom!"
        media in 6.5 .. 7.9 -> "Parabéns Sua media é $media. Você foi bom."
        media in 6.0 .. 6.4 -> "Parabéns Sua media é $media. Você foi ok."
        else -> "Você não foi bem. Sua media foi $media. Estude mais da proxima vez!!"
    }
    println(message)
}

//Função 11
fun temperatura(a: Float) {

    var fahrenheit = a * 1.8 + 32

    println(fahrenheit)
}

