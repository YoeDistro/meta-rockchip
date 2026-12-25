SOC_FAMILY = "rk3308"

DEFAULTTUNE ?= "cortexa35-crypto"

ROCKCHIP_CLOSED_TPL ?= True

require conf/machine/include/soc-family.inc
require conf/machine/include/rockchip-defaults.inc
require conf/machine/include/arm/armv8a/tune-cortexa35.inc
require conf/machine/include/rockchip-wic.inc

SERIAL_CONSOLES = "1500000;ttyS0"

KBUILD_DEFCONFIG ?= "defconfig"

UBOOT_SUFFIX ?= "itb"
UBOOT_ENTRYPOINT ?= "0x06000000"

PREFERRED_PROVIDER_trusted-firmware-a = "${@'rockchip-rkbin-tf-a' if d.getBool('RKBIN_RK3308_LATEST') else 'rk3308-rkbin'}"
PREFERRED_PROVIDER_rockchip-rkbin-ddr = "${@'rockchip-rkbin-ddr' if d.getBool('RKBIN_RK3308_LATEST') else 'rk3308-rkbin'}"
PREFERRED_PROVIDER_rockchip-rkbin-tf-a = "${@'rockchip-rkbin-tf-a' if d.getBool('RKBIN_RK3308_LATEST') else 'rk3308-rkbin'}"
PREFERRED_PROVIDER_rockchip-rkbin-optee-os = "${@'rockchip-rkbin-optee-os' if d.getBool('RKBIN_RK3308_LATEST') else 'rk3308-rkbin'}"
