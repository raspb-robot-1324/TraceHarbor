package dev.orbit.traceharbor.content

import kotlin.math.abs

// Row-major tiles. A route must visit every buoy in order before docking.
data class Chart(val name: String, val reefs: Set<Int>, val stops: List<Int>)
val charts = listOf(
    Chart("Breakwater", setOf(6, 7, 8, 16, 17), listOf(4, 12, 24)),
    Chart("North passage", setOf(2, 6, 11, 13, 18, 21), listOf(15, 7, 4, 24)),
    Chart("Tidal race", setOf(1, 8, 11, 16, 18, 23), listOf(20, 12, 2, 4, 24))
)

data class Route(val chart: Chart, val path: List<Int> = listOf(0)) {
    val next = chart.stops.firstOrNull { it !in path }
    val complete get() = next == null
    val deadEnd get() = !complete && (0..24).none(::legal)
    fun legal(tile: Int): Boolean {
        val here = path.last()
        return !complete && tile in 0..24 && tile !in path && tile !in chart.reefs &&
            (tile !in chart.stops || tile == next) &&
            abs(here / 5 - tile / 5) + abs(here % 5 - tile % 5) == 1
    }
    fun move(tile: Int) = if (legal(tile)) copy(path = path + tile) else this
    fun undo() = if (path.size > 1) copy(path = path.dropLast(1)) else this

    // Depth is bounded by the 25 tiles. Reject dead ends when suggesting a move.
    fun solution(): List<Int>? {
        if (complete) return path
        return (0..24).filter(::legal).sortedBy { tile ->
            abs(tile / 5 - next!! / 5) + abs(tile % 5 - next % 5)
        }.firstNotNullOfOrNull { move(it).solution() }
    }
}
