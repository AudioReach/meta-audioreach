DESCRIPTION = "AudioReach configurations"
HOMEPAGE = "https://github.com/Audioreach/audioreach-conf"

LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=849c526521c1203a789a87389d328892"

SRCREV = "e928ef06fbe6066c6c1e6a0c77d0ce10ed89bfbb"

SRC_URI = "git://github.com/Audioreach/audioreach-conf.git;protocol=https;branch=master;tag=v${PV}"

EXTRA_OECONF:append:qcom = " --with-qcom"

inherit autotools pkgconfig

do_compile[noexec] = "1"

ALLOW_EMPTY:${PN} = "1"
FILES:${PN} += "${datadir}/alsa/ucm2/conf.virt.d/*"
