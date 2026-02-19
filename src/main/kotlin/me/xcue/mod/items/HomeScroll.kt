package me.xcue.mod.items

import com.hypixel.hytale.codec.Codec
import com.hypixel.hytale.server.core.inventory.ItemStack
import me.xcue.mod.HomeScrolls

class HomeScroll(private val plugin: HomeScrolls) {
    companion object {
        fun isHomeScroll(stack: ItemStack): Boolean {
            return stack.getFromMetadataOrNull("IsHomeScroll", Codec.BOOLEAN) == true
        }

    }

    fun asItem(): ItemStack {
        return ItemStack(plugin.config.get().assetId).withMetadata("IsHomeScroll", Codec.BOOLEAN, true)
    }
}