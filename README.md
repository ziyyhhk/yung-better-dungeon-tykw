# YUNG's Better Dungeons — Fabric 26.1 port

Fabric port of [YUNG's Better Dungeons](https://github.com/yungnickyoung/YUNGs-Better-Dungeons) for Minecraft 26.1, together with the Fabric build of [YUNG's API](https://github.com/yungnickyoung/YUNGs-API) that it depends on.

Both projects are LGPL-3.0, originally by YUNGNICKYOUNG.

## What's in here

| Directory | Contents |
| --- | --- |
| `yungsapi/` | YUNG's API source (Fabric build) |
| `betterdungeons/` | YUNG's Better Dungeons source (Fabric build) |

## Building

CI builds everything: see `.github/workflows/build.yml`. Locally:

```bash
# 1. build the API
cd yungsapi
./gradlew :Fabric:build :Common:build

# 2. stage the API jars where Better Dungeons expects them
mkdir -p ../betterdungeons/Common/libs ../betterdungeons/Fabric/libs
cp Common/build/libs/YungsApi-26.1.2-Common-6.1.3.jar ../betterdungeons/Common/libs/
cp Fabric/build/libs/YungsApi-26.1.2-Fabric-6.1.3.jar ../betterdungeons/Fabric/libs/

# 3. build the mod
cd ../betterdungeons
./gradlew :Fabric:build
```

The resulting mod jars land in `yungsapi/Fabric/build/libs/` and `betterdungeons/Fabric/build/libs/`.

## Installing

Put both jars in your `mods` folder (Better Dungeons requires YUNG's API), along with Fabric API, Fabric Loader and Cloth Config for Minecraft 26.1.

## Notes

- Structures, loot tables, advancements, processors and template pools are shared with the NeoForge build through the `Common` module, so every dungeon (skeleton, zombie, spider, small, and the Nether dungeon) is identical to upstream.
- The Nether dungeon only generates in Nether biomes; the overworld dungeons only generate in overworld biomes (see the `has_structure` biome tags).
- NeoForge-only extras (e.g. its datapack biome modifier for removing vanilla dungeons) are handled on Fabric through Fabric API's `BiomeModifications` in `VanillaRemovalModuleFabric`.

## Changes vs upstream

- Fabric Loader pin raised from 0.18.6 to 0.19.3 in Better Dungeons (YUNG's API requires 0.19.3+).
- Fixed a broken template reference: `zombie_dungeon/terminators/big_stairs_terminators.json` pointed at `zombie_dungeon/big_stairs_crumbled_0` instead of `zombie_dungeon/big_stairs/big_stairs_crumbled_0`.
- `BoxOctree`: allocation-free fuzzy boundary test, and `intersectsAnyBox` now prunes subtrees using a conservative expanded boundary.
- `AquiferOverrideMask`: the bitset is allocated lazily; `NoiseChunkMixin` skips the override path entirely when no EnhancedBeardifier is active.
- `DungeonContext`: banner/chest counters are plain ints instead of `WeakReference<Integer>` (removes garbage and a lost-count hazard).

