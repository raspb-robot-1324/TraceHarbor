package dev.orbit.traceharbor.platform

import android.app.Application
import com.pico.spatial.ui.foundation.dsl.launch
import dev.orbit.traceharbor.mainApp

class SpatialApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        launch(::mainApp)
    }
}
