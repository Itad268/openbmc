LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

inherit allarch
inherit systemd

S = "${UNPACKDIR}"

RDEPENDS:${PN} += "bash"

SRC_URI += "\
    file://60-santabarbara-arp.conf \
    file://santabarbara-early-sys-init \
    file://santabarbara-eth-policy-route \
    file://santabarbara-eth-policy-route.service \
    file://santabarbara-rt-tables.conf \
    file://santabarbara-eid-init.service \
    file://santabarbara-eid-init \
    file://santabarbara-sys-init.service \
    file://santabarbara-tray-location-init \
    file://santabarbara-tray-location-init.service \
    "

SYSTEMD_PACKAGES = "${PN}"
SYSTEMD_SERVICE:${PN} = " \
    santabarbara-eid-init.service \
    santabarbara-eth-policy-route.service \
    santabarbara-sys-init.service \
    santabarbara-tray-location-init.service \
    "

FILES:${PN} += " \
    ${systemd_system_unitdir}/* \
    ${libdir}/sysctl.d/* \
    ${sysconfdir}/iproute2/rt_tables.d/* \
    "

do_install() {
    install -d ${D}${libexecdir}
    install -d ${D}${libexecdir}/plat-svc
    install -m 0755 ${UNPACKDIR}/santabarbara-early-sys-init ${D}${libexecdir}/plat-svc
    install -m 0755 ${UNPACKDIR}/santabarbara-eid-init ${D}${libexecdir}/plat-svc
    install -m 0755 ${UNPACKDIR}/santabarbara-eth-policy-route ${D}${libexecdir}/plat-svc
    install -m 0755 ${UNPACKDIR}/santabarbara-tray-location-init ${D}${libexecdir}/plat-svc

    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${UNPACKDIR}/santabarbara-eid-init.service ${D}${systemd_system_unitdir}
    install -m 0644 ${UNPACKDIR}/santabarbara-eth-policy-route.service ${D}${systemd_system_unitdir}
    install -m 0644 ${UNPACKDIR}/santabarbara-sys-init.service ${D}${systemd_system_unitdir}
    install -m 0644 ${UNPACKDIR}/santabarbara-tray-location-init.service ${D}${systemd_system_unitdir}

    install -d ${D}${libdir}/sysctl.d
    install -m 0644 ${UNPACKDIR}/60-santabarbara-arp.conf ${D}${libdir}/sysctl.d

    install -d ${D}${sysconfdir}/iproute2/rt_tables.d
    install -m 0644 ${UNPACKDIR}/santabarbara-rt-tables.conf \
        ${D}${sysconfdir}/iproute2/rt_tables.d/santabarbara.conf
}
