package me.xcue.mod.services

import com.hypixel.hytale.server.core.universe.PlayerRef
import me.xcue.hylib.api.events.PlayerRightClickEvent
import me.xcue.mod.items.HomeScroll

class HomeScrollService {
    fun onUse(e: PlayerRightClickEvent) {
        val item = e.item ?: return
        if (!HomeScroll.isHomeScroll(item)) return

        val playerRef = e.playerRef.store.getComponent(e.playerRef, PlayerRef.getComponentType()) ?: return

        // TODO Open the teleportation menu
    }
}