package me.xcue.mod.commands

import com.hypixel.hytale.component.Ref
import com.hypixel.hytale.component.Store
import com.hypixel.hytale.server.core.Message
import com.hypixel.hytale.server.core.command.system.CommandContext
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand
import com.hypixel.hytale.server.core.entity.entities.Player
import com.hypixel.hytale.server.core.inventory.transaction.ItemStackTransaction
import com.hypixel.hytale.server.core.universe.PlayerRef
import com.hypixel.hytale.server.core.universe.world.World
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore
import me.xcue.mod.HomeScrolls
import me.xcue.mod.items.HomeScroll

class HomeScrollCommand(private val plugin: HomeScrolls) :
    AbstractPlayerCommand("home-scroll", "Create a home teleportation scroll.") {
    override fun execute(
        ctx: CommandContext,
        store: Store<EntityStore?>,
        ref: Ref<EntityStore?>,
        pRef: PlayerRef,
        world: World,
    ) {
        val stack = HomeScroll(plugin)
        val p = store.getComponent(ref, Player.getComponentType()) ?: return
        val transaction: ItemStackTransaction = p.inventory.combinedHotbarFirst.addItemStack(stack.asItem())
        val remainder = transaction.remainder

        if (remainder != null) {
            pRef.sendMessage(Message.raw("Player's inventory was full. Item not received."))
        }
    }
}