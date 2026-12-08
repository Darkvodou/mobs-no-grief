# Mobs No Grief

A lightweight server-side Fabric mod for Minecraft 26.3.

Explosions from these sources still deal damage and knockback, but no longer break blocks or start fires:

- Creepers (charged included)
- Ghast fireballs (including fireballs deflected by a player)
- BetterNether hydrogen jellyfish (death explosion). Optional: if BetterNether is not installed, nothing happens.

The `mob_griefing` gamerule is left untouched, so villagers and other mobs behave normally. TNT, beds, respawn anchors, etc. are not affected.

## Requirements

- Minecraft 26.3
- Fabric Loader 0.19.5+
- Java 25

Fabric API is not required. Only the server needs the mod.

## Build

```
./gradlew build
```

The jar is written to `build/libs/`.

## Credits

Based on [Creeper No Break](https://github.com/lyuwenhan/minecraft-java-edition-mods/tree/main/creeper-no-break) by Wenhan (MIT).

## License

MIT
