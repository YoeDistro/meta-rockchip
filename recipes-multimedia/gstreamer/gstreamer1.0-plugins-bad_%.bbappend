PACKAGECONFIG:append:rockchip = "${@' v4l2codecs' if d.getBool('ENABLE_STATELESS_VPU_GST') else ''}"
