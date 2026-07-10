#
# Copyright (C) 2020 The LineageOS Project
#
# SPDX-License-Identifier: Apache-2.0
#

# Inherit from samurai device
$(call inherit-product, device/realme/samurai/device.mk)

# Inherit some common Lineage stuff.
$(call inherit-product, vendor/lineage/config/common_full_phone.mk)

# Device identifier. This must come after all inclusions.
PRODUCT_BRAND := realme
PRODUCT_DEVICE := samurai
PRODUCT_MANUFACTURER := realme
PRODUCT_MODEL := RMX1931
PRODUCT_NAME := lineage_samurai

PRODUCT_GMS_CLIENTID_BASE := android-oppo

PRODUCT_BUILD_PROP_OVERRIDES += \
    BuildDesc="RMX1931-user 11 RKQ1.200928.002 1625457120608 release-keys" \
    BuildFingerprint=realme/RMX1931/RMX1931L1:11/RKQ1.200928.002/1625457120608:user/release-keys \
    DeviceName=RMX1931 \
    DeviceProduct=RMX1931 \
    SystemDevice=RMX1931 \
    SystemName=RMX1931

TARGET_HAS_UDFPS := true
TARGET_SUPPORTS_QUICK_TAP := true
TARGET_ENABLE_BLUR := true
