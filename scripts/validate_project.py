#!/usr/bin/env python3
"""Static checks for the experimental RMX3834 LineageOS project."""
from pathlib import Path
import re
import sys

ROOT = Path(__file__).resolve().parents[1]
required = [
    "README.md",
    "lineage-branch.txt",
    "device/realme/RMX3834/Android.bp",
    "device/realme/RMX3834/AndroidProducts.mk",
    "device/realme/RMX3834/BoardConfig.mk",
    "device/realme/RMX3834/device.mk",
    "device/realme/RMX3834/lineage_RMX3834.mk",
    "docs/BUILD_STATUS.md",
    "docs/LINEAGE_BUILD_PLAN.md",
    "docs/ROM_ARCHITECTURE.md",
]
errors = []
for item in required:
    if not (ROOT / item).is_file():
        errors.append(f"Missing required file: {item}")

if errors:
    print("\n".join(f"ERROR: {e}" for e in errors))
    sys.exit(1)

branch = (ROOT / "lineage-branch.txt").read_text().strip()
product = (ROOT / "device/realme/RMX3834/lineage_RMX3834.mk").read_text()
products = (ROOT / "device/realme/RMX3834/AndroidProducts.mk").read_text()
device = (ROOT / "device/realme/RMX3834/device.mk").read_text()
board = (ROOT / "device/realme/RMX3834/BoardConfig.mk").read_text()

checks = {
    "LineageOS branch marker": branch == "lineage-22.2",
    "LineageOS common product config": "vendor/lineage/config/common_full_phone.mk" in product,
    "RMX3834 product name": "PRODUCT_NAME := lineage_RMX3834" in product,
    "RMX3834 lunch target": "lineage_RMX3834-userdebug" in products,
    "Soong namespace registration": "PRODUCT_SOONG_NAMESPACES" in device,
    "UMS9230 platform marker": "ums9230_hulk" in board,
}
for label, passed in checks.items():
    print(f"{'PASS' if passed else 'FAIL'}: {label}")
    if not passed:
        errors.append(label)

# These are deliberately warnings until matching, trustworthy sources are audited.
print("\nINTEGRATION AUDIT (manual verification still required)")
for label, path in [
    ("Device tree implementation", "device/realme/RMX3834"),
    ("Proprietary vendor files", "vendor/realme/RMX3834"),
    ("Kernel source/config", "kernel/realme/RMX3834"),
]:
    folder = ROOT / path
    files_in_folder = [p for p in folder.rglob("*") if p.is_file()] if folder.exists() else []
    print(f"INFO: {label}: {len(files_in_folder)} tracked working files; inspect provenance and completeness.")

print("\nThis script does not sync Android source, compile a ROM, or validate bootability.")
print("No flashable firmware is produced.")
sys.exit(1 if errors else 0)
