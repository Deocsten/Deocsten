# Potential Funicular Client

Potential Funicular is a public, client-side Minecraft 1.8.9 project built on
Minecraft Forge. Forge provides the 1.8.9 mod loader and lets users install
other compatible client mods. This repository does not contain a separate
launcher or redistribute Minecraft.

## Features

- Right Shift opens the settings menu.
- HUD modules: FPS, left/right CPS, movement keys, and server ping.
- Drag the HUD panel in the menu to change its position.
- Arrow keys rotate the camera while in-game; the speed is configurable.
- Toggle the vanilla block-breaking crack overlay.
- Apply an optional low-graphics preset for particle, graphics, shadow,
  ambient-occlusion, and render-distance settings.
- Settings are stored in the Forge configuration file.

The client does not automate attacks, movement, or network packets. A client
cannot improve the route or latency of an internet connection; the ping HUD is
for monitoring only.

## Build

Use Java 8 and Gradle 2.14.1, then run:

```sh
gradle setupDecompWorkspace
gradle build
```

The distributable jar is written to `build/libs/`. ForgeGradle 2.1 is an old
build tool and is not compatible with recent Java versions.

## Install

1. Install the Forge 1.8.9 profile (`11.15.1.2318`) in the Minecraft launcher.
2. Put the built Potential Funicular jar in that profile's `mods` directory.
3. If desired, obtain the matching OptiFine 1.8.9 release from the official
   OptiFine website and install its jar into the same profile's `mods`
   directory. OptiFine is not bundled or redistributed here.
4. Add other Forge 1.8.9-compatible mods to the profile's `mods` directory.

This is a Forge-based client distribution rather than a standalone launcher:
the client features are packaged as a client-side Forge jar so Forge can load
OptiFine and additional mods.
