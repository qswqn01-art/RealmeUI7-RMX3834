# RealmeUI7 RMX3834 Architecture

## Android platform
- Android 15 AOSP base
- frameworks/base
- packages/SystemUI
- packages/apps/Settings

These platform projects must come from a matching Android source manifest.
They are not copied or fabricated inside this device repository.

## Device integration
- device/realme/RMX3834
- vendor/realme/RMX3834
- kernel/realme/RMX3834

## Planned visual work
- Realme-inspired SystemUI
- Quick Settings redesign
- Settings interface
- Resource overlays
- Launcher and icon integration
- Animation and typography

## Hardware requirements still unresolved
- Verified vendor blobs
- Kernel source and configuration
- Partition configuration
- Device-specific init and fstab
- Verified boot and recovery integration

## Build status
This repository is a development foundation.
It is not yet a bootable ROM.
