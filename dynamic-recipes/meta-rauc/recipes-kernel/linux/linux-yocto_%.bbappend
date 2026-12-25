# the overlay demo mounts /etc and /home with overlayfs
KERNEL_FEATURES:append:rk-rauc-demo = "${@' features/overlayfs/overlayfs.scc' if d.getBool('RK_OVERLAY_DEMO') else ''}"
