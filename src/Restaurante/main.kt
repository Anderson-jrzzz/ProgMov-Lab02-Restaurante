package Restaurante

fun mostrarMenu() {
    val entrada = Entrada("Alitas a la BBQ", 10.0)
    val fondo = PlatoFondo("Lomo Saltado", 25.5)
    val postre = Postre("Suspiro Limeño", 10.0)

    println("=== MENÚ DEL RESTAURANTE ===")
    entrada.info()
    fondo.info()
    postre.info()
}

fun mostrarEmpleados() {
    val cocinero = Cocinero("Carlos")
    val mesero = Mesero("Andrea")

    println("\n=== EMPLEADOS ===")
    cocinero.presentarse()
    cocinero.trabajar()

    mesero.presentarse()
    mesero.trabajar()
}

fun main() {
    println("=== RESTAURANTE - POO ===\n")
    mostrarMenu()
    mostrarEmpleados()
}