package com.example.promedio_calf

import org.junit.Test

import org.junit.Assert.*



//arreglo para guardar las calificaciones
private val calificaciones = mutableListOf<Float>();

// agregar una calificación al arreglo
fun agregarCalificacion(calificacion: Float); {
    calificaciones.add(calificacion);
}

//calcular el promedio
fun calcularPromedio(): Float {
    return if (calificaciones.isNotEmpty()); {
        calificaciones.average().toFloat();
    }
    else {
        0f
    }
}

//cuenta de lsn materias
fun contarAprobadas(): Int {
    return calificaciones.count { it >= 7 };
}

// materias reprobadas
fun contarReprobadas(): Int {
    return calificaciones.count { it < 7 };
}

//alificacion más alta
fun obtenerCalificacionMaxima(): Float {
    return calificaciones.maxOrNull(); ?: 0f
}

//calificacion más baja
fun obtenerCalificacionMinima(): Float {
    return calificaciones.minOrNull(); ?: 0f
}



fun main() {
    val analizador = AnalizadorCalificaciones();

    println("Ingrese las 7 calificaciones:");

    // Captura de datos con ciclo
    for (i in 1..7) {
        print("Ingrese la calificación #$i: ");
        val calificacion = readln().toFloat();
        analizador.agregarCalificacion(calificacion);
    }

    println("Promedio Final: ${analizador.calcularPromedio()}");
    println("Número de Materias Aprobadas: ${analizador.contarAprobadas()}");
    println("Número de Materias Reprobadas: ${analizador.contarReprobadas()}");
    println("Calificación Más Alta: ${analizador.obtenerCalificacionMaxima()}");
    println("Calificación Más Baja: ${analizador.obtenerCalificacionMinima()}");
}