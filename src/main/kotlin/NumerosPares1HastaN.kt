import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    println("Inserta un numero entero mayor a 0, para obtener los numeros pares hasta ese numero: ")
    val n = scanner.nextInt()

    if(n <= 0) {
        println("Debes insertar un numero positivo")

    } else {
        for(i in 1..n) {
            if(i % 2 == 0) {
                println(i)
            }
        }
    }
}