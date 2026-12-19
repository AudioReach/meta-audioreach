SUMMARY = "AudioReach Graph Service"

LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=ef516c5438f1b599326a5e207572f477"

SRCREV = "f50c31e2d0b082f3c50ae01c8a2559606fd9c7f1"
SRC_URI = "git://git@github.com/Audioreach/audioreach-graphservices.git;protocol=https;branch=master;tag=v${PV}"

DEPENDS = "glib-2.0"
DEPENDS:append:qcom = " libdiag"
EXTRA_OECONF += "--with-syslog --with-glib --without-cutils"
EXTRA_OECONF:append:qcom = " --with-qcom --without-ats_transport_tcp_ip \
                             --without-ats_data_logging --with-msm-audio-ion-disable \
                             --without-dummy_diag --with-libdiag_headers \
"

SOLIBS = ".so*"
FILES_SOLIBSDEV = ""
INSANE_SKIP:${PN} = "dev-so"

# audioreach-kernel-headers provides UAPI headers (linux/msm_audio.h) needed by
# osal shmem DMA based implementation.
PACKAGECONFIG[audio_dma_support] = "--with-audio_dma_support, --without-audio_dma_support, audioreach-kernel-headers"

PACKAGECONFIG:append:qcom = " audio_dma_support"
PACKAGECONFIG[are_on_apps] = "--with-are-on-apps, --without-are-on-apps"
PACKAGECONFIG[mdsp_proc] = "--with-mdsp-proc, --without-mdsp-proc"

# Keyed on the SoC family (SOC_FAMILY is a machine override), not on a machine
# name, so that every Shikra board gets MDSP support and not only the
# reference machines.
PACKAGECONFIG:append:shikra = " mdsp_proc"

# ATS Media Control Service (MCS) for ARC/QACT real time calibration: builds
# libmcs.so, which libar-ats dlopen()s at runtime. libmcs reads
# mixer_paths_<card>.xml and mcs_defs_<card>.xml from ${sysconfdir}.
# mcs_test (in the same package) drives libmcs without ARC/QACT.
PACKAGECONFIG[mcs] = "--with-mcs --with-mcs-config-path=${sysconfdir}, --without-mcs, tinyalsa expat audioreach-audio-utils audioreach-conf"
PACKAGECONFIG:append:qcom = " mcs"

PACKAGES =+ "${PN}-mcs"
FILES:${PN}-mcs = "${libdir}/libmcs.so ${bindir}/mcs_test"
# opened by name with dlopen(), no versioned SONAME
INSANE_SKIP:${PN}-mcs = "dev-so"
RRECOMMENDS:${PN}:append = "${@bb.utils.contains('PACKAGECONFIG', 'mcs', ' ${PN}-mcs', '', d)}"

inherit autotools pkgconfig
RRECOMMENDS:${PN} = " \
   kernel-module-audio-pkt \
   kernel-module-spf-core \
"
RDEPENDS:${PN}:append:qcom = " diag-router"
