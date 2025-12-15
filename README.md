# Grey

A light IntelliJ theme ported from [nvim-grey](https://github.com/yorickpeterse/nvim-grey).

## Philosophy

From the original nvim-grey:

> A grayscale Neovim theme with a focus on readability and minimalism. Colors are used sparingly to highlight important information, rather than turning your editor into a christmas tree.

## Installation

### Manual

1. Build the plugin: `./gradlew buildPlugin` (or use IntelliJ's build)
2. Install from disk: **Settings → Plugins → ⚙️ → Install Plugin from Disk**
3. Select the generated `.zip` file from `build/distributions/`

## Activation

1. **Settings → Appearance & Behavior → Appearance**
2. Set **Theme** to "Grey"
3. The editor color scheme should auto-select. If not, set **Editor color scheme** to "Grey"

## Color Palette

| Color | Hex | Usage |
|-------|-----|-------|
| Background | `#f2f2f2` | Editor background |
| Black | `#000000` | Text, keywords (bold) |
| Grey | `#5e5e5e` | Comments, line numbers |
| Green | `#1C5708` | Strings |
| Blue | `#1561b8` | Numbers, links |
| Red | `#c4331d` | Errors |
| Orange | `#a55000` | Annotations, escape sequences |
| Dark Yellow | `#b37f02` | Warnings |
| Purple | `#5c21a5` | Visited links |

## License

MIT
