fun main() {
    print("Ingresa el número del mes (1-12): ")
    val mes = readLine()?

    if (mes != null) {

        when (mes) {
            in 1..6 -> println(" Seleccionaste Primer Semestre")
            in 7..12 -> println(" Seleccionaste Segundo Semestre")
            else -> println("Debes ingresar un número válido")
        }


        when (mes) {
            in 1..4 -> println("Primer Cuatrimestre")
            in 5..8 -> println("Segundo Cuatrimestre")
            in 9..12 -> println("Tercer Cuatrimestre")
            else -> println("Mes no válido")
        }
    } else {
        println("Debes ingresar un número válido")
    }
}
