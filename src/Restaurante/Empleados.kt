package Restaurante

// Clase abstracta
abstract class Empleado(open val nombre: String) {
    abstract val puesto: String
    abstract fun presentarse()
}

// Interfaz
interface AccionEmpleado {
    fun trabajar()
}

// Subclases de empleados
class Cocinero(override val nombre: String) : Empleado(nombre), AccionEmpleado {
    override val puesto = "Cocinero"
    override fun presentarse() = println("Hola, soy $nombre y soy $puesto.")
    override fun trabajar() = println("$nombre está preparando los platos.")
}

class Mesero(override val nombre: String) : Empleado(nombre), AccionEmpleado {
    override val puesto = "Mesero"
    override fun presentarse() = println("Hola, soy $nombre y soy $puesto.")
    override fun trabajar() = println("$nombre está atendiendo a los clientes.")
}