# Frags Liquid

Two separate Android apps in one repository: **Frags Liquid Widgets** and **Frags Liquid Icons**, sharing `liquid-core`.

## Visual target: real liquid glass, not a grey gradient

The intended material is a refractive lens over a real backdrop: curved/distorted backdrop sampling, directional specular highlights on the perimeter, a thin inner rim, and editable tint/opacity. A flat translucent rectangle or grey gradient does not meet the design requirement.

**Important Android platform constraint:** a regular launcher widget cannot freely sample arbitrary pixels behind itself. Full live backdrop refraction can be delivered in the in-app editor where the app owns the backdrop, but launcher-hosted widgets need a host-supported snapshot/backdrop mechanism. The widget app must label any fallback honestly rather than pretend a tint is refraction.

## Apps

- `app-widgets`: widget studio and home-screen widget provider.
- `app-icons`: separate icon-pack companion and preview.
- `liquid-core`: shared rendering primitives.

## Build and releases

JDK 17 + Android SDK 35. A tag named `v*` triggers `.github/workflows/release.yml`, which builds both APKs and attaches them to a GitHub Release. A release only exists after a successful workflow run.

## Samsung Theme Park

The icon app is separate, but a normal Android icon-pack APK is not automatically a Samsung Theme Park import package. Theme Park import/export compatibility must be implemented and validated against the target One UI/Theme Park version before claiming this app can be loaded there.

## Status

Initial source scaffold. Not yet a validated installable release. Rendering and Theme Park integration require real-device testing.
