require ${@ 'recipes-kernel/linux/linux-yocto_rauc.inc' if bb.utils.to_boolean(d.getVar('RK_RAUC_DEMO'), False) else ''}

# the overlay demo mounts /etc and /home with overlayfs
KERNEL_FEATURES:append:rk-rauc-demo = "${@' features/overlayfs/overlayfs.scc' if bb.utils.to_boolean(d.getVar('RK_OVERLAY_DEMO'), False) else ''}"
