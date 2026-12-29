How to Report a Potential Vulnerability
=======================================

If you would like to report a public issue in this layer (for example,
one with a released CVE number), please send it to the yocto-patches
mailing list (yocto-patches@lists.yoctoproject.org) with
"[meta-rockchip]" in the subject, copying the maintainer listed in the
README.

If you are dealing with a not-yet-released or urgent issue, please send
it privately to the maintainer listed in the README, copying the Yocto
Project Security team at security@yoctoproject.org. Include as many
details as possible: the machine, the recipe and its version, the
layer's revision, and any example code, if available.

Scope
-----

This covers the layer's own metadata: its recipes, classes, machine
configurations, kernel configuration fragments, and patches. Issues in
the software it builds, such as the Linux kernel, U-Boot, Trusted
Firmware-A, or Rockchip's binary firmware, belong with those projects,
and issues in another layer's recipes belong with that layer.

Branches maintained with security fixes
---------------------------------------

Fixes are made on master first, and backported to a release branch on
request while the corresponding Yocto Project release is maintained.
The [Releases page](https://www.yoctoproject.org/development/releases/)
lists which releases those are.
