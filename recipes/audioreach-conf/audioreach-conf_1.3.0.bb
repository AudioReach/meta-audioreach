DESCRIPTION = "AudioReach configurations"
HOMEPAGE = "https://github.com/Audioreach/audioreach-conf"

LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=849c526521c1203a789a87389d328892"

SRCREV = "fe6e0eeb3fbd927003761bd9fc09786acf7bb429"

SRC_URI = "git://github.com/Audioreach/audioreach-conf.git;protocol=https;branch=master;tag=v${PV}"

EXTRA_OECONF:append:qcom = " --with-qcom"

inherit autotools pkgconfig

do_compile[noexec] = "1"

# The calibration data of every target is packaged on its own, so that a layer
# can replace the data of single targets by providing a package with the same
# name, and so that a target-specific image does not have to carry the data of
# all the other targets. ${PN} keeps the shared files and depends on all the
# target packages, which keeps existing dependencies on audioreach-conf working.
ACDB_TARGETS = "\
    arduino-monza \
    glymur \
    hawi \
    kaanapali \
    mahua \
    maili \
    nord \
    qcm6490 \
    qcs615 \
    qcs8275 \
    qcs8300 \
    qcs9075 \
    qcs9100 \
    shikra-cqs \
    shikra-iqs \
    sm8750 \
    talos-lyra \
    x1e80100 \
"

PACKAGE_BEFORE_PN += "${@' '.join('${PN}-' + t for t in d.getVar('ACDB_TARGETS').split())}"

FILES:${PN}-arduino-monza = "${sysconfdir}/acdbdata/arduino_monza ${sysconfdir}/acdbdata/monaco_gertrude"
FILES:${PN}-glymur = "${sysconfdir}/acdbdata/GLYMUR"
FILES:${PN}-hawi = "${sysconfdir}/acdbdata/HAWI"
FILES:${PN}-kaanapali = "${sysconfdir}/acdbdata/Kaanapali"
FILES:${PN}-mahua = "${sysconfdir}/acdbdata/MAHUA"
FILES:${PN}-maili = "${sysconfdir}/acdbdata/MAILI"
FILES:${PN}-nord = "${sysconfdir}/acdbdata/NORD_RIDE ${sysconfdir}/acdbdata/NORD_RRD"
FILES:${PN}-qcm6490 = "${sysconfdir}/acdbdata/QCS6490_RB3Gen2 ${sysconfdir}/acdbdata/QCM6490_IDP"
FILES:${PN}-qcs615 = "${sysconfdir}/acdbdata/TALOS_EVK"
FILES:${PN}-qcs8275 = "${sysconfdir}/acdbdata/MONACO_EVK"
FILES:${PN}-qcs8300 = "${sysconfdir}/acdbdata/qcs8300"
FILES:${PN}-qcs9075 = "${sysconfdir}/acdbdata/LEMANS_EVK"
FILES:${PN}-qcs9100 = "${sysconfdir}/acdbdata/qcs9100"
FILES:${PN}-shikra-cqs = "${sysconfdir}/acdbdata/shikra_cqs_evk"
FILES:${PN}-shikra-iqs = "${sysconfdir}/acdbdata/shikra_iqs_evk"
FILES:${PN}-sm8750 = "${sysconfdir}/acdbdata/SM8750_MTP"
FILES:${PN}-talos-lyra = "${sysconfdir}/acdbdata/qcs615_snd_card"
FILES:${PN}-x1e80100 = "${sysconfdir}/acdbdata/X1E80100"

RDEPENDS:${PN} += "${@' '.join('${PN}-' + t for t in d.getVar('ACDB_TARGETS').split())}"

ALLOW_EMPTY:${PN} = "1"
FILES:${PN} += "${datadir}/alsa/ucm2/conf.virt.d/*"
