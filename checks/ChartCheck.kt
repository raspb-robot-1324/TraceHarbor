import dev.orbit.traceharbor.content.*

fun main() {
    for (chart in charts) {
        val start = Route(chart)
        check(start.move(6) == start && start.undo() == start)
        val path = checkNotNull(start.solution()) { chart.name }
        val end = path.drop(1).fold(start) { route, tile ->
            val moved = route.move(tile)
            check(moved.undo() == route && moved.move(tile) == moved)
            moved
        }
        check(end.complete && path.filter { it in chart.stops } == chart.stops)
        println(chart.name + " solved " + path)
    }
}
