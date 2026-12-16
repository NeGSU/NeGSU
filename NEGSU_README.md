# NeGSU — Next Generation Super User

Fork dari SukiSU-Nova (GPL-3.0). Atribusi ke SukiSU / KernelSU tetap dipertahankan sesuai lisensi.

## Sudah diubah (Fase 1)
- Nama aplikasi NeGSU; applicationId, namespace, package Kotlin, JNI (`Java_com_negsu_app_*`), AIDL (`com.negsu.zako`) dan ksud semuanya sudah `com.negsu.app`
- Ikon launcher (adaptive, round, monochrome/themed, splash, playstore) dari gambar beruang
- Semua ikon launcher vektor lama diganti PNG; varian ikon (alt/logo/zako) disatukan jadi satu
- Tema: warna dasar graphite + honey, bentuk lebih bulat, tipografi baru
- ksud (`userspace/ksud/build.rs`) dan kernel (`kernel/Kbuild`) default package diarahkan ke `com.negsu.app`

## BELUM dikerjakan / belum diverifikasi
- Layout layar (Home, Superuser, Module, Settings) belum didesain ulang. Itu 499 file Kotlin dengan dua mode UI (Material + Miuix).
- Belum pernah dikompilasi. Environment ini tidak punya Android SDK dan tidak bisa akses dl.google.com.

## WAJIB: tanda tangan manager vs kernel
Kernel hanya mengenali manager yang hash sertifikat tanda tangannya cocok dengan `KSU_EXPECTED_SIZE` / `KSU_EXPECTED_HASH` di `kernel/Kbuild`.
NeGSU.apk yang kamu tanda tangani dengan keystore sendiri TIDAK akan dikenali kernel SukiSU bawaan.
Solusi: build kernel dengan `KSU_EXPECTED_SIZE` dan `KSU_EXPECTED_HASH` dari keystore NeGSU, atau pakai fitur Dynamic Manager.

## Build lewat Termux
```
git init && git add . && git commit -m "NeGSU"
git remote add origin https://github.com/NeGSU/NeGSU.git
git branch -M main && git push -u origin main
```
Build APK paling realistis lewat GitHub Actions (.github/workflows), karena butuh NDK, Rust, dan SDK 37.
