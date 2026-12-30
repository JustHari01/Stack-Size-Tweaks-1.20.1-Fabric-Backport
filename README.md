# Stack Size Tweaks (UNOFFICIAL) — Fabric 1.20.1

This community backport is based on [Timbas’s MIT-licensed Stack Size Tweaks 0.3.4](https://github.com/Timbascool/StackSizeTweaks/tree/ecd984e8304fbe0184a2bfdb00f3a1baaa0988fc). It is independent of the original project. See LICENSE for attribution.

## Installation

Install Fabric Loader 0.16.14 or later, Fabric API 0.92.2 for Minecraft 1.20.1 and YetAnotherConfigLib 3.6.6 for Fabric 1.20.1. Mod Menu 7.2.2 is optional on the client. Keep the same mod version and stack limits on the server and every client. Use a new test world or a backup.

Default limits include 256 blocks, 512 ordinary items and 128 food items per stack. Configure categories or individual item overrides in config/stacksizetweaks.json5. Restart both sides after changes.

## Save and network compatibility

Minecraft 1.20.1 predates item data components. This port computes limits from item classes and vanilla properties. Counts above 127 use integer Count tags and an extended packet format. Vanilla clients and unrelated stack limit mods are incompatible. Other mods may assume counts fit in a signed byte. Back up before installing, lowering limits or removing this mod. Split stacks to vanilla limits and save with the mod installed before removal. Avoid extreme limits in automation or storage systems.

## Build

Use JDK 21, Python 3 and Gradle 8.14.3. Run `python dependencies.py` followed by `gradle build`. The script verifies the pinned YACL and Mod Menu downloads. Java bytecode targets 17. The output is in build/libs.

AI tools assisted with the backport, testing and documentation.
