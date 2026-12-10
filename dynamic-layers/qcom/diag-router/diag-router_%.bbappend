# Start diag-router at boot. The prebuilt recipe installs only the binary, so
# libdiag clients such as ATS (audioreach-graphservices, loaded in PipeWire
# through AGM) fail Diag_LSM_Init() and ATS/MCS never come up.
FILESEXTRAPATHS:prepend := "${THISDIR}/files:"
SRC_URI:append = " file://diag-router.service"

inherit systemd

SYSTEMD_SERVICE:${PN} = "diag-router.service"
SYSTEMD_AUTO_ENABLE:${PN} = "enable"

do_install:append() {
    install -Dm 0644 ${UNPACKDIR}/diag-router.service \
        ${D}${systemd_system_unitdir}/diag-router.service
}
