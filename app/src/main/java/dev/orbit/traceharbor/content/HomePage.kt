package dev.orbit.traceharbor.content

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val mint = Color(0xff73efcd)
private val ocean = Color(0xff122237)

@Composable
private fun label(value: String, size: Int = 19, color: Color = Color.White) {
    BasicText(value, style = TextStyle(color = color, fontSize = size.sp))
}

@Composable
fun HomePage() {
    var index by remember { mutableStateOf(0) }
    var route by remember { mutableStateOf(Route(charts.first())) }
    var hint by remember { mutableStateOf<Int?>(null) }
    var stuck by remember { mutableStateOf(false) }
    fun update(newRoute: Route) {
        route = newRoute
        hint = null
        stuck = false
    }
    Column(Modifier.fillMaxSize().background(ocean),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(9.dp, Alignment.CenterVertically)) {
        label("TRACE HARBOR    /    0${index + 1}    ${route.chart.name}", 24, mint)
        label(when {
            route.complete -> "Docked in ${route.path.size - 1} moves"
            route.deadEnd -> "No moves left. Undo a move."
            stuck -> "No route to dock. Undo a move."
            else -> "Visit numbers in order, then dock. Never cross your wake."
        })
        repeat(5) { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                repeat(5) { col ->
                    val tile = row * 5 + col
                    val stop = route.chart.stops.indexOf(tile)
                    val legal = route.legal(tile)
                    val here = tile == route.path.last()
                    val bg = when {
                        here -> mint
                        tile == hint -> Color(0xffffcb71)
                        tile in route.path -> Color(0xff266c71)
                        tile in route.chart.reefs -> Color(0xff091422)
                        legal -> Color(0xff426890)
                        else -> Color(0xff233951)
                    }
                    Box(Modifier.size(66.dp).background(bg, RoundedCornerShape(14.dp))
                        .clickable(enabled = legal) { update(route.move(tile)) }, Alignment.Center) {
                        label(when {
                            here -> "You"
                            tile in route.path -> "•"
                            tile in route.chart.reefs -> "×"
                            tile == 24 -> "Dock"
                            stop >= 0 -> (stop + 1).toString()
                            legal -> "+"
                            else -> ""
                        }, 19, if (here || tile == hint) ocean else Color.White)
                    }
                }
            }
        }
        Row {
            listOf("Undo", "Reset", if (route.complete) "Next chart" else "Hint").forEach { action ->
                Box(Modifier.padding(5.dp).background(Color(0xff28435e), RoundedCornerShape(24.dp))
                    .clickable {
                        when (action) {
                            "Undo" -> update(route.undo())
                            "Reset" -> update(Route(route.chart))
                            "Hint" -> {
                                hint = route.solution()?.getOrNull(route.path.size)
                                stuck = hint == null
                            }
                            else -> {
                                index = (index + 1) % charts.size
                                update(Route(charts[index]))
                            }
                        }
                    }.padding(20.dp, 12.dp)) { label(action) }
            }
        }
    }
}
