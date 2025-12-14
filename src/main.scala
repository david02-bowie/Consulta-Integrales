object Main:
  def main(args: Array[String]): Unit =

    // 1) MÉTODO DE SIMPSON 1/3
    def simpson13(funcion: Double => Double, inicio: Double, fin: Double): Double =
      val punto_central = (inicio + fin) / 2
      val suma_ponderada = funcion(inicio) + 4 * funcion(punto_central) + funcion(fin)
      (fin - inicio) * suma_ponderada / 6

    // 2) CÁLCULO DE DIFERENCIA ABSOLUTA
    def diferencia(real: Double, aproximado: Double): Double =
      math.abs(real - aproximado)

    // 3) CONJUNTO DE EJERCICIOS
    val ejercicios = List(
      (() => simpson13(x => -x*x + 8*x - 12, 3, 5), 7.33),
      (() => simpson13(x => 3*x*x, 0, 2), 8.0),
      (() => simpson13(x => x + 2*x*x - x*x*x + 5*x*x*x*x, -1, 1), 3.333),
      (() => simpson13(x => (2*x + 1) / (x*x + x), 1, 2), 1.09861),
      (() => simpson13(x => math.exp(x), 0, 1), 1.71828),
      (() => simpson13(x => 1 / (x - 1), 2, 3), 0.828427),
      (() => simpson13(x => 1 / (1 + x*x), 0, 1), 0.785398)
    )

    // 4) EJECUCIÓN Y EVALUACIÓN
    val evaluaciones = ejercicios.map { (resolver, valor_teorico) =>
      val valor_aprox = resolver()
      val margen_error = diferencia(valor_teorico, valor_aprox)
      (valor_aprox, margen_error)
    }

    // 5) IMPRESIÓN DE RESULTADOS
    evaluaciones.zipWithIndex.foreach { case ((resultado, error_calc), indice) =>
      println(s"Integral ${indice + 1}:")
      println(s"  Aproximación = $resultado")
      println(s"  Error absoluto = $error_calc\n")
    }
