# NeGSU — Next Generation Super User
<img align='right' src='docs/NeGSU.png' width='200px' alt="NeGSU logo">

A kernel-based root manager for Android.

> **Bahasa Indonesia:** NeGSU adalah fork dari **SukiSU Nova**. Sebagian besar source code berasal dari SukiSU Nova (yang sendiri berasal dari KernelSU). Perubahan di NeGSU baru sebatas nama, ikon, tema, dan package. Lihat bagian [Credits](#credits).

> **Notice:** NeGSU is a fork of [**SukiSU Nova**](https://github.com/SukiSU-Nova/SukiSU-Nova). **The large majority of the source code in this repository comes from SukiSU Nova**, which in turn is derived from [KernelSU](https://github.com/tiann/KernelSU). All credit for that work belongs to its original authors. NeGSU is **not** affiliated with or endorsed by SukiSU, SukiSU Nova or KernelSU.

[![License: GPL 3.0 or later](https://img.shields.io/badge/License-GPL%203.0%20or%20later-orange.svg?logo=gnu)](https://www.gnu.org/licenses/gpl-3.0.html)

## Status

Early development. So far NeGSU differs from SukiSU Nova only in:

- Name, application ID and package (`com.negsu.app`)
- App icon and in-app launcher icon
- Theme palette, shapes and typography

Screens, features and kernel-side code are otherwise inherited unchanged. A redesigned UI is planned but not done yet.

## Features (inherited from SukiSU Nova)

1. Kernel-based `su` and permission management.
2. App Profile: keep root access in a cage.
3. KPM support.
4. Built-in Zygisk (NyaZygisk).
5. Theme Store.
6. Kernel Extension Center: CPU/vvar spoofing, AVC log spoofing, version spoofing, SUSFS and mount view hiding.
7. Built-in SUSFS management tools.
8. Dual UI: Miuix / Material 3 Expressive.

Compatibility, KPM requirements and kernel integration notes are the same as upstream; see the [SukiSU Nova README](https://github.com/SukiSU-Nova/SukiSU-Nova#readme) and its guides.

## Important: manager signature

The kernel only accepts a manager whose signing certificate matches `KSU_EXPECTED_SIZE` and `KSU_EXPECTED_HASH` in `kernel/Kbuild`. An NeGSU APK signed with your own keystore will **not** be recognized by a stock SukiSU kernel. Build the kernel with the size and hash of your NeGSU signing key, or use the Dynamic Manager feature. The default manager package name for kernel and ksud is `com.negsu.app`.

## Credits

NeGSU exists only because of the work of others:

- **[SukiSU Nova](https://github.com/SukiSU-Nova/SukiSU-Nova)**: the direct upstream and source of most of this code. Lead maintainer: [ShirkNeko](https://github.com/ShirkNeko).
- **[KernelSU](https://github.com/tiann/KernelSU)** by weishu ([tiann](https://github.com/tiann)): the original project SukiSU is derived from.
- **[KernelPatch](https://github.com/bmax121/KernelPatch)**: basis of the KPM support.
- **[susfs](https://gitlab.com/simonpunk/susfs4ksu)**: kernel patches and userspace modules for hiding.
- **NyaZygisk**: built-in Zygisk implementation.
- **/xxksu**: reference for kernel compatibility support.
- **[Kyant0/AndroidLiquidGlass](https://github.com/Kyant0/AndroidLiquidGlass)** (Apache 2.0): adapted for the liquid glass components.

Full upstream acknowledgements are in the upstream repositories linked above.

## License

- All files under the `kernel` directory are licensed under [GPL-2.0-only](kernel/LICENSE).
- All other parts are licensed under [GPL-3.0-or-later](LICENSE), as in SukiSU Nova.
- The original SukiSU launcher icons (anime artwork under a special license) and their license files have been **removed**. The NeGSU icon is the project's own artwork.

Because NeGSU is derived from GPL code, it remains free software: you may use, study, modify and redistribute it under the same terms. Original copyright and license notices from upstream are kept in the source files.

## Build

See `NEGSU_README.md` for build and push notes.
