# 'RK_RAUC_DEMO' indicates the user wants to use the
# rauc demo configuration from this layer
OVERRIDES .= "${@ ':rk-rauc-demo' if d.getBool('RK_RAUC_DEMO') else ''}"
IMAGE_INSTALL:append:rk-rauc-demo = " abd-partition"
IMAGE_INSTALL:append:rk-rauc-demo = " ${@ 'data-partition-overlay' if d.getBool('RK_OVERLAY_DEMO') else ''}"
