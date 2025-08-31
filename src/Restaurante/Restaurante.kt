package Restaurante

open class Plato(open var nombre: String, open var precio: Double) {

    open var costoTotal: Double
        get() = precio * 1.18   // incluye IGV (18%)
        set(valor) {
            precio = valor / 1.18
        }

    open val tipo = "Plato genérico"

    open fun info() {
        println("[$tipo] $nombre - Precio base: S/$precio - Con IGV: S/$costoTotal")
    }
}

// Subclases de platos
class Entrada(nombre: String, precio: Double) : Plato(nombre, precio) {
    override val tipo = "Entrada"
}

class PlatoFondo(nombre: String, precio: Double) : Plato(nombre, precio) {
    override val tipo = "Plato de fondo"
}

class Postre(nombre: String, precio: Double) : Plato(nombre, precio) {
    override val tipo = "Postre"
}