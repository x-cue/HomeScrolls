package me.xcue.mod.storage

import com.hypixel.hytale.codec.Codec
import com.hypixel.hytale.codec.KeyedCodec
import com.hypixel.hytale.codec.builder.BuilderCodec
import com.hypixel.hytale.codec.codecs.map.EnumMapCodec
import com.hypixel.hytale.codec.validation.Validators
import me.xcue.mod.Rank

class HomeScrollsConfig {
    companion object {
        val CODEC = BuilderCodec.builder(HomeScrollsConfig::class.java) {
            HomeScrollsConfig()
        }.append(
            KeyedCodec("TeleportMessage", Codec.STRING), { config, value -> config.teleportMessage = value },
            { config -> config.teleportMessage })
            .addValidator(Validators.nonNull())
            .add()
            .append(
                KeyedCodec("TeleportSound", Codec.STRING), { config, value -> config.teleportSound = value },
                { config -> config.teleportSound })
            .addValidator(Validators.nonNull())
            .add()
            .append(
                KeyedCodec("AssetId", Codec.STRING), { config, value -> config.assetId = value },
                { config -> config.assetId })
            .addValidator(Validators.nonNull())
            .add()
            .append(
                KeyedCodec("TeleportTimer", EnumMapCodec(Rank::class.java, Codec.INTEGER, true), true),
                { config, value -> config.teleportTimers = value },
                { config -> config.teleportTimers })
            .addValidator(Validators.nonNull())
            .addValidator(Validators.requiredMapKeysValidator(Rank.entries.toTypedArray()))
            .add()
            .build()
    }

    var teleportTimers = mutableMapOf(Rank.DEFAULT to 10, Rank.VIP to 8, Rank.VIP_PLUS to 6, Rank.VIP_PLUS_PLUS to 4)

    var teleportMessage = "You are being teleports in {time}"
    var teleportSound = "SomeSound"
    var assetId = "Teleport_Scroll"
}