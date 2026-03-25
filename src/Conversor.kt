fun celsiusAFahrenheit(c: Double) : Double { return (c*1.8)+32}
fun fahrenheitACelsius(f: Double) : Double { return (f-32)/1.8}
fun celsiusAKelvin(c : Double) : Double { return c+273.15}


fun convertir(valor :Double, desde :String, hasta :String): Double {
    val resultado : Double = when{
        desde == "celsius" && hasta == "fahrenheit" -> celsiusAFahrenheit(valor)
        desde == "fahrenheit" && hasta == "celsius" -> fahrenheitACelsius(valor)
        desde == "celsius" && hasta == "kelvin" -> celsiusAKelvin(valor)
        else -> 0.0
    }
    return resultado
}

fun main(){

    println("100°C son igual a ${convertir(100.0, "celsius", "fahrenheit")}°F")
    println("0°C son igual a ${convertir(0.0, "celsius", "kelvin")}°K")
    println("32°F son igual a ${convertir(32.0, "fahrenheit", "celsius")}°C")


}
