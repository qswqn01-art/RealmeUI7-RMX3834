# LineageOS 22.2 plan — RMX3834

## Selected platform
- LineageOS branch: lineage-22.2
- Android base: Android 15
- Target: Realme Note 50 (RMX3834)
- SoC family reported by the device: Unisoc UMS9230H
- Board reported by the device: ums9230_hulk

## Important status
LineageOS 22.2 is a source branch, not proof that this phone is supported.
This repository currently contains only a preliminary product/device skeleton.
There is no verified RMX3834 device tree, vendor tree, kernel tree, init/fstab,
partition map, recovery configuration, or successful build.

## Source checkout (Linux build host only)
Use a supported 64-bit Linux build machine with sufficient RAM and free disk.
Do not attempt a full LineageOS source sync or compilation inside Termux on
the Realme Note 50 (4 GB RAM).

Initialize the upstream source in a separate workspace:

```bash
mkdir -p ~/android/lineage
cd ~/android/lineage
repo init -u https://github.com/LineageOS/android.git -b lineage-22.2 --git-lfs --no-clone-bundle
```

Do not run `repo sync` for an RMX3834 build until the device tree, vendor
dependencies, and kernel sources have been audited and a suitable build host
is available. The full source checkout is large and does not make this device
automatically supported.

## Product integration
The product file is `device/realme/RMX3834/lineage_RMX3834.mk`.
It inherits LineageOS common phone configuration and the local device config.
The inherited LineageOS makefile is available only after the LineageOS source
tree has been initialized.

## Required engineering work before a build
1. Audit and adapt a genuine RMX3834 device tree for this exact Android base.
2. Identify and verify proprietary vendor blobs from matching stock firmware.
3. Verify kernel source, defconfig, modules, and Android 15 compatibility.
4. Determine exact partition layout, dynamic partition groups, AVB/vbmeta,
   boot/vendor_boot/init_boot, recovery, and fstab requirements from trusted
   device data. Do not guess these values.
5. Add init, sepolicy, HAL, audio, camera, graphics, radio, and power integration.
6. Build in a clean Linux environment and inspect build logs and image metadata.
7. Perform independent compatibility review before any device testing.

## Safety
This repository does not generate a flashable image yet. Never flash an
unverified image or modify bootloader/partition state based on this skeleton.
