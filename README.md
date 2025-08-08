# Untitled Duck Add-on

A Fabric add-on for Untitled Duck Mod that provides quality of life tweaks for duck and goose behavior in Minecraft 1.21.1.

## Features

### 🦆 **Duck Tweaks**
- **Fish Feeding Prevention**: Prevents players from feeding fish to ducks
- **Fish → Kelp Replacement**: When ducks dive and "catch" fish, they hold kelp instead

### 🪿 **Goose Tweaks**
- **Weapon Pickup Prevention**: Prevents geese from picking up weapons (swords, axes, tridents, etc.)
- **Meat/Fish Pickup Prevention**: Prevents geese from picking up meat and fish items
- **Complete Item Blocking**: Option to prevent geese from picking up any items at all

## Requirements

- **Minecraft**: 1.21.1
- **Fabric Loader**: 0.16.14+
- **Fabric API**: 0.110.0+
- **Java**: 21+
- **Untitled Duck Mod**: Any compatible version

## Installation

1. Install Fabric Loader for Minecraft 1.21.1
2. Download and install Fabric API
3. Install Untitled Duck Mod
4. Install ModMenu (optional, for configuration)
5. Place this add-on mod in your mods folder

## Configuration

All features can be configured through ModMenu. The mod will create a config file at `config/untitled-duck-addon.json` with options for:
- Duck fish feeding prevention
- Duck fish-to-kelp replacement
- Goose weapon pickup blocking
- Goose meat/fish pickup blocking
- Complete goose item pickup blocking

## Building

```bash
./gradlew build
```

The built jar will be in `build/libs/`.

## License

This project is licensed under the MIT License.

## Credits

Created for use with [Untitled Duck Mod](https://github.com/Okabintaro/UntitledDuckMod) by Suel_ki, Okabintaro, and contributors.