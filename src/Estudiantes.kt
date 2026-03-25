
data class Estudiantes (val nombre : String, val grado : String, val notas : List<Int> ){
    val promedio : Double = notas.average()
}


fun main(){
    val estudiante1 = Estudiantes("Steven", "quinto", listOf(70,75,70,60,75))
    val estudiante2 = Estudiantes("Mango", "quinto", listOf(80,68,92,73,69))
    val estudiante3 = Estudiantes("Red", "quinto", listOf(60,70,59,72,68))
    val estudiante4 = Estudiantes("Kerim", "quinto", listOf(70,70,70,60,79))
    val estudiante5 = Estudiantes("Naro", "quinto", listOf(70,80,70,60,71))

    val lista : MutableList<Estudiantes> = mutableListOf()
    lista.add(estudiante1)
    lista.add(estudiante2)
    lista.add(estudiante3)
    lista.add(estudiante4)
    lista.add(estudiante5)


    val procesarLista : (List<Estudiantes>) -> Unit =  {

        lista -> for (e in lista) {println("Top#${lista.indexOf(e)+1} ${e.nombre} : ${e.promedio}")}

    }

    procesarLista(lista.filter { it.promedio >= 70.0 }.sortedByDescending { it.promedio }.take(3))

}