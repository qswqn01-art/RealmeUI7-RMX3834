# Linux Build Host Planning

A full LineageOS Android build is not suitable for a 4 GB Android phone running
Termux. Use a supported 64-bit Linux workstation or cloud VM with ample memory,
fast storage, and stable network access.

## Before syncing source
1. Verify the RMX3834 device tree, vendor blobs, and kernel source.
2. Confirm that each source is for the exact device and compatible software base.
3. Review the official LineageOS 22.2 build documentation.
4. Check current host package requirements and storage recommendations in the
   official documentation; they can change between releases.

## Source branch
The project records `lineage-22.2` in `lineage-branch.txt`. This is a selected
platform branch, not proof that RMX3834 is supported by LineageOS.

## Build boundary
This repository does not yet contain a verified device integration. Do not
start a full build expecting a working device image until the bring-up checklist
is satisfied. No flashing or partition-writing procedure is provided here.
