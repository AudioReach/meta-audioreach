SUMMARY = "Pipewire pal plugins"
DESCRIPTION = "Pipewire plugin for AudioReach to enable PAL card integration and audio routing"

LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=91f36d19ef812a054b22d918288de2b5"

SRCREV = "65124a0d98e44f0e3fa5c61db681a0d37a200e54"
SRC_URI = "git://github.com/AudioReach/audioreach-pipewire-plugin.git;protocol=https;branch=master;tag=v${PV}"

inherit autotools pkgconfig

DEPENDS = "audioreach-graphmgr pipewire audioreach-pal audioreach-pal-headers audioreach-graphservices"

FILES:${PN} += "${libdir}/pipewire-0.3/*.so"
FILES:${PN} += "${datadir}/pipewire/pipewire.conf.d/pw-pal-plugin.conf"
FILES:${PN} += "${datadir}/pipewire/pipewire-pulse.conf.d/pal-compress-offload-sink.conf"
FILES:${PN} += "${datadir}/wireplumber/wireplumber.conf.d/60-disable-alsa.conf"
FILES:${PN} += "${datadir}/wireplumber/wireplumber.conf.d/90-device-detection.conf"
FILES:${PN} += "${datadir}/wireplumber/scripts/90-device-detection.lua"
FILES:${PN} += "${datadir}/pipewire/pipewire.conf.d/deep-buffer-combine-stream.conf"
FILES:${PN} += "${datadir}/pipewire/pipewire.conf.d/low-latency-combine-stream.conf"
