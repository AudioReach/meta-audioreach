SUMMARY = "AudioReach Graph Service"

LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=ef516c5438f1b599326a5e207572f477"

SRCREV = "fbc1ab4cdd01384cc133e863037ee88fb0d49fbb"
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

inherit autotools pkgconfig
RRECOMMENDS:${PN} = " \
   kernel-module-audio-pkt \
   kernel-module-spf-core \
"
RDEPENDS:${PN}:append:qcom = " diag-router"
