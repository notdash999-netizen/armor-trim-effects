# ATE (Armor Trim Effects) Mod

A Minecraft 1.21.5 Fabric mod that adds special effects when wearing full sets of armor with matching trim patterns.

## Phase 1 - Core Armor Trim Effects (COMPLETED)

### Features Implemented:
- **Full Set Detection**: Players must wear all 4 armor pieces (helmet, chestplate, leggings, boots) with the same trim pattern to receive effects
- **Permanent Effects**: Effects are applied permanently while wearing the full set and removed when the set is incomplete
- **18 Trim Patterns Supported**:
  - Spire → Strength I
  - Eye → Regeneration I
  - Snout → Fire Resistance I
  - Rib → Haste I
  - Vex → Invisibility I
  - Ward → Absorption I
  - Tide → Conduit Power I
  - Wild → Hero of the Village I
  - Coast → Water Breathing I
  - Dune → Speed I
  - Sentry → Resistance I
  - Wayfinder → Slow Falling I
  - Shaper → Luck I
  - Silence → Health Boost I
  - Raiser → Saturation I
  - Host → Glowing I
  - Flow → Jump Boost I
  - Bolt → Dolphin's Grace I

### Technical Details:
- Effects are checked every second (20 ticks) for performance optimization
- Only effects applied by this mod (marked as ambient) are removed when sets are incomplete
- Mixed trim patterns result in no effects being applied

### Testing Phase 1:

1. **Build the mod**: `./gradlew build`
2. **Install**: Copy the built JAR from `build/libs/` to your Fabric mods folder
3. **Test in-game**:
   - Equip 4 pieces of armor with the same trim pattern
   - You should receive the corresponding effect permanently
   - Remove one piece - the effect should disappear
   - Mix trim patterns - no effects should be applied

### Debug Command:
- `/debugtrims effects` - Forces a trim effect check and logs debug information

### Known Limitations (Phase 1):
- Trim detection is currently basic and may need refinement
- No material effects yet (coming in Phase 2)
- No effect upgrades yet (coming in Phase 3)

## Upcoming Phases:

### Phase 2 - Armor Material Effects
- Add fractional bonuses for trim materials (e.g., Diamond = +0.25 Armor per piece)
- Linear stacking of material bonuses

### Phase 3 - Effect Upgrades and Polish
- Upgrade existing effects when potions are consumed
- Disable trim crafting (natural finding only)
- Enhanced debug commands
- Code cleanup and optimization

## Development Notes:
- Built for Minecraft 1.21.5 with Fabric Loader
- Uses Fabric API for event handling and commands
- Modular design for easy expansion in future phases
