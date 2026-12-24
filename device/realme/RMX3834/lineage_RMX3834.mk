# LineageOS 22.2 product definition for Realme Note 50 RMX3834.
# This is a product skeleton, not a verified device port.

$(call inherit-product, $(SRC_TARGET_DIR)/product/base.mk)
$(call inherit-product, vendor/lineage/config/common_full_phone.mk)
$(call inherit-product, device/realme/RMX3834/device.mk)

PRODUCT_NAME := lineage_RMX3834
PRODUCT_DEVICE := RMX3834
PRODUCT_BRAND := realme
PRODUCT_MODEL := Realme Note 50
PRODUCT_MANUFACTURER := realme
PRODUCT_RELEASE_NAME := Realme Note 50
