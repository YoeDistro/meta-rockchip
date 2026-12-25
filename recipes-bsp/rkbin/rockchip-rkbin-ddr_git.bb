DESCRIPTION = "Rockchip Firmware for DDR init (TPL in U-Boot terms)"

require rockchip-rkbin.inc

RKBIN_BINVERS:rk3308 ?= "v2.10"
RKBIN_BINFILE:rk3308 ?= "rk3308_ddr_589MHz_uart4_m0_${RKBIN_BINVERS}.bin"
RKBIN_DEPLOY_FILENAME:rk3308 ?= "ddr-rk3308.bin"

RKBIN_BINVERS:rk3566 ?= "v1.23"
RKBIN_BINFILE:rk3566 ?= "rk3566_ddr_1056MHz_${RKBIN_BINVERS}.bin"
RKBIN_DEPLOY_FILENAME:rk3566 ?= "ddr-rk3566.bin"

RKBIN_BINVERS:rk3568 ?= "v1.23"
RKBIN_BINFILE:rk3568 ?= "rk3568_ddr_1560MHz_${RKBIN_BINVERS}.bin"
RKBIN_DEPLOY_FILENAME:rk3568 ?= "ddr-rk3568.bin"

RKBIN_BINVERS:rk3588s ?= "v1.18"
RKBIN_BINFILE:rk3588s ?= "rk3588_ddr_lp4_2112MHz_lp5_2400MHz_${RKBIN_BINVERS}.bin"
RKBIN_DEPLOY_FILENAME:rk3588s ?= "ddr-rk3588.bin"

DDRBIN_TOOL_SOC:rk3568 ?= "rk356x"
DDRBIN_TOOL_SOC:rk3308 ?= "rk3308"
DDRBIN_TOOL_SOC:rk3566 ?= "rk356x"
DDRBIN_TOOL_SOC:rk3588s ?= "rk3588"

# The following is only required if DDR bin blob needs to be modified
# (e.g. different UART controller, UART mux, or baudrate)
# RKBIN_DDR_RECONFIGURE = True if it needs to be modified, all below logic needs to
# depend on that value being True, and not run if False.
RKBIN_DDR_RECONFIGURE ?= False

# The tool (ddrbin_tool.py) for modifying the DDR bin is from rockchip-rkbin-native...
DEPENDS += "${@'rockchip-rkbin-native' if d.getBool('RKBIN_DDR_RECONFIGURE') else ''}"

# ... and it expects a file as input, which is named ddrbin_param.txt in the tree.
SRC_URI += "${@'file://ddrbin_param.txt' if d.getBool('RKBIN_DDR_RECONFIGURE') else ''}"

python __anonymous() {
    # Because rockchip-rkbin.inc inherits bin_package and we need to run some step before
    # the install task re-enable do_configure task.
    # We could use
    #  do_configure[noexec] = "${@'False' if d.getBool('RKBIN_DDR_RECONFIGURE') else 'True'}"
    # but this spams the console with deprecation warnings, see
    # https://bugzilla.yoctoproject.org/show_bug.cgi?id=13808
    if d.getBool('RKBIN_DDR_RECONFIGURE'):
        d.delVarFlag("do_configure", "noexec")
}

do_configure() {
	if [ "${RKBIN_DDR_RECONFIGURE}" = "True" ]; then
		# ddrbin_tool.py always modifies a date in the DDR blob, based on current time.
		# This is bad for reproducibility and hashequiv usage, so use the commit author
		# date of the last change made to the DDR bin.
		# DATE must be max 17-character long!
		RKBIN_DDR_DATE=$(git log --pretty=format:"%ad" --date=format:"%Y%m%d-%H:%M:%S" -1 -- ${S}/${RKBIN_BINDIR}${RKBIN_BINFILE})
		# DDRBIN_TOOL_SOC is mostly useless except for rk3528 for now. It needs to match one string in the global
		# chip_list array in ddrbin_tool.py.
		if [ -z "${DDRBIN_TOOL_SOC}" ]; then
			bbfatal "Non-empty DDRBIN_TOOL_SOC:<MACHINE> required!"
		fi
		# Modify blob with appropriate settings stored in ddrbin_params.txt
		ddrbin_tool.py ${DDRBIN_TOOL_SOC} ${UNPACKDIR}/ddrbin_param.txt ${S}/${RKBIN_BINDIR}${RKBIN_BINFILE} --verinfo_editable "${RKBIN_DDR_DATE}"
	fi
}
