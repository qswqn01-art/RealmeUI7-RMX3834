# RMX3834 Device Bring-up Checklist

This checklist records evidence required before attempting a real Android build.
A checked item must be backed by a source that matches the exact device and
software release; a similar model is not sufficient proof.

## Device identity
- [x] Model identifier recorded: RMX3834
- [x] Platform reported: ums9230_hulk / Unisoc UMS9230H
- [x] Architecture reported: arm64
- [ ] Confirm exact regional hardware revision
- [ ] Record stock firmware build and package provenance

## Required source components
- [ ] Device tree with a documented upstream/source revision
- [ ] Vendor blobs extracted from a matching stock firmware release
- [ ] Kernel source matching the device's shipping kernel
- [ ] Kernel defconfig and required modules
- [ ] Init scripts, fstab, ueventd rules, and device permissions
- [ ] HAL/service configuration and SELinux policy
- [ ] Partition layout and dynamic-partition metadata
- [ ] AVB and boot-image configuration reviewed by an experienced maintainer

## Android integration
- [ ] Confirm LineageOS 22.2 build compatibility for all required components
- [ ] Add only verified repositories to the manifest/dependency list
- [ ] Run static checks and source consistency checks
- [ ] Complete a full build on a suitable Linux build host
- [ ] Review build logs and image metadata
- [ ] Hardware testing and independent review

## Safety gate
Do not treat a successful CI check as proof of device compatibility.
Do not flash experimental images. This repository currently has no verified
bootable image and no validated recovery path.
