package acuario

fun construirAcuario() {
    val acuario1 = Acuario()
    acuario1.imprimirTamano()

    val acuario2 = Acuario(ancho = 25)
    acuario2.imprimirTamano()

    val acuario3 = Acuario(alto = 35, largo = 110)
    acuario3.imprimirTamano()

    val acuario4 = Acuario(ancho = 25, alto = 35, largo = 110)
    acuario4.imprimirTamano()

    println("\n--- Acuario 7 (Prueba de Filtros) ---")
    val acuario7 = Acuario(numeroDePeces = 29)
    acuario7.imprimirTamano()
    acuario7.volumen = 70
    acuario7.imprimirTamano()

    println("\n--- Probando TanqueTorre ---")
    val miTorre = TanqueTorre(alto = 40, diametro = 25)
    miTorre.imprimirTamano()
}

fun main() {
    construirAcuario()
}