package me.xcue.mod

import com.hypixel.hytale.logger.HytaleLogger
import com.hypixel.hytale.server.core.plugin.JavaPlugin
import com.hypixel.hytale.server.core.plugin.JavaPluginInit
import me.xcue.hylib.api.events.PlayerRightClickEvent
import me.xcue.mod.commands.HomeScrollCommand
import me.xcue.mod.services.HomeScrollService
import me.xcue.mod.storage.HomeScrollsConfig

/* This is the main class: the entry point for your plugin.
 * Use the setup function to register commands or event listeners.
 */

class HomeScrolls(init: JavaPluginInit) : JavaPlugin(init) {
    companion object {
        val LOGGER: HytaleLogger = HytaleLogger.forEnclosingClass()
    }

    val config = this.withConfig("HomeScrollsConfig", HomeScrollsConfig.CODEC)

    init {
        LOGGER.atInfo().log("Hello from ${this.name} version ${this.manifest.version}")
    }

    override fun setup() {
        LOGGER.atInfo().log("Setting up plugin ${this.name}")
        config.save()

        commandRegistry.registerCommand(HomeScrollCommand(this))
        eventRegistry.register(PlayerRightClickEvent::class.java, HomeScrollService()::onUse)
    }
}

