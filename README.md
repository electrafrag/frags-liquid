# Frags Liquid

Frags Liquid is a two-app Android customization project:

- **Frags Liquid Widgets** — home-screen widgets and a live customization studio.
- **Frags Liquid Icons** — a separate third-party icon-pack app with ADW/Nova-compatible resources.

Shared rendering code is in `liquid-core`.

## Visual requirement: actual liquid glass

The studio preview uses an Android 13+ AGSL RuntimeShader over a supplied bitmap backdrop. It bends backdrop sample coordinates to create a curved lens/refraction effect and adds a directional specular highlight plus an inner edge rim. Tint and opacity controls feed into the shader. This is intentionally different from placing a grey gradient over a card.

**Android launcher limitation:** normal home-screen widgets do not have unrestricted access to the pixels behind them. The editor preview demonstrates real bitmap-backed refraction; a launcher widget can only show true live background refraction if the launcher/host supplies a backdrop image or snapshot. The current Glance home widget is a compatibility-style glass panel, not falsely described as live refraction.

## Apps

- `app-widgets`: widget editor, preview, and a Glance home-screen clock widget.
- `app-icons`: separate icon pack app, icon gallery, `res/xml/appfilter.xml`, `drawable.xml`, and original vector icon artwork.
- `liquid-core`: AGSL liquid-glass shader and renderer.

## Samsung Good Lock / Theme Park

The icon app declares standard third-party icon-pack discovery actions and provides ADW-format `appfilter.xml` mappings. Samsung documents third-party icon-pack use in Theme Park, and Theme Park guides show selecting a pack installed from the Play Store.

On a Galaxy phone:
1. Install **Frags Liquid Icons**.
2. Open **Good Lock → Theme Park → Icon → Create New**.
3. Tap **Iconpack** and select the installed Frags Liquid pack if it appears in the third-party pack list.
4. Save the icon theme, then apply it.

Theme Park's exact pack discovery can vary by One UI/Theme Park release. This repo has not yet been verified on a physical Samsung device, so the first release must be treated as a compatibility test until confirmed.

## Build

Requirements: JDK 17, Android SDK 35, Gradle 8.11.1.

```bash
gradle :app-widgets:assembleDebug :app-icons:assembleDebug
```

Debug APKs:
- `app-widgets/build/outputs/apk/debug/app-widgets-debug.apk`
- `app-icons/build/outputs/apk/debug/app-icons-debug.apk`

## GitHub Releases

To test a build immediately, open **Actions → Build and publish APKs → Run workflow**. The workflow uploads both APKs as a downloadable artifact. To publish a versioned release, push a version tag such as `v0.1.0`; the same workflow builds both apps and attaches:
- `Frags-Liquid-Widgets.apk`
- `Frags-Liquid-Icons.apk`

The workflow also runs a build validation on pushes to `main`. No release should be considered available until its workflow succeeds.

## Current development status

Initial implementation is in progress. The AGSL preview, two app modules, icon-pack resource structure, and CI release workflow are committed. Build validation and physical Samsung Theme Park testing are still outstanding.
