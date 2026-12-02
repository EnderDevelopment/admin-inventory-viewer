# Minecraft Fabric Admin Inventory Viewer Mod

Admin Inventory Viewer is a Minecraft Fabric mod that adds a `/seeinv` inventory viewer command for inspecting and modifying the inventory of an online player on Minecraft 1.21.11. It provides a server-side admin inventory tool for viewing player inventories and adding or removing items through a chest-style interface.

## Install

1. Install Java 21 or newer.
2. Install Fabric Loader compatible with Minecraft 1.21.11.
3. Install Fabric API for Minecraft 1.21.11.
4. Place the compiled `seeinv` mod JAR in the server's `mods` directory.
5. Start or restart the Fabric server.

## Use

1. Join the server with the player whose inventory you want to inspect online.
2. Run the command:

```text
/seeinv <playername>
```

Example:

```text
/seeinv Alex
```

3. A three-row chest-style inventory menu opens.
4. View the target player's inventory and move items into or out of the displayed inventory to give or take items.
5. If the specified player is not online or cannot be found, the command reports that the player was not found.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/072d871f-13a7-46ab-a6e8-bf037e5ec037?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=072d871f-13a7-46ab-a6e8-bf037e5ec037
