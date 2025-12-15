# Grey

A light IntelliJ theme ported from [nvim-grey](https://github.com/yorickpeterse/nvim-grey).

## Philosophy

From the original nvim-grey:

> A grayscale Neovim theme with a focus on readability and minimalism. Colors are used sparingly to highlight important information, rather than turning your editor into a christmas tree.

## Installation

### Manual

1. Build the plugin: `./gradlew clean buildPlugin`
2. Install from disk: **Settings → Plugins → ⚙️ → Install Plugin from Disk**
3. Select `build/libs/grey-0.0.1.jar`

**Requirements**: Java 21 or higher

**Build outputs**:
- Plugin JAR: `build/libs/grey-0.0.1.jar`
- Distribution ZIP: `build/distributions/grey-0.0.1.zip`

## Activation

1. Go to **Settings -> Appearance & Behavior -> Appearance**
2. Set **Theme** to "Grey"
3. The editor color scheme should auto-select. If not, set **Editor color scheme** to "Grey"
4. Go to **Settings -> Appearance & Behavior -> File colors**
5. Uncheck "Enable file colors"
