fun main() {
    val peso: Int = 80
    val altura: Double = 1.81
    val imc = peso/ (altura * altura)
    val tu = when {
        imc < 18.5 -> "tiene Bajo peso"
        imc >= 18.5 && imc <= 24.9 -> "es Normal"
        imc >= 25 && imc <= 9 -> "tienes Sobrepeso"
        else -> "tiene Obesidad"
    }

    val resultado = "%.2f".format(imc)
    println("Su IMC es $resultado usted $tu")
}