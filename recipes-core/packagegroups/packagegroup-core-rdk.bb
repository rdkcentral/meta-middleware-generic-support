SUMMARY = "Packagegroup for CoreRDK middleware layer"
PACKAGE_ARCH = "${MIDDLEWARE_ARCH}"

LICENSE = "MIT"

inherit packagegroup volatile-bind-gen

# For interim development and package deployment to test should be using pre release tags
PV = "8.7.3.1"

# PRs are preferred to be incremented during development stages for any updates in corresponding
#  contributing component revision intakes.
# With release prior to release, PV gets reset to production semver and PR gets reset to r0
PR = "r0"

# Community is migrating to DAC2.0 based BOLT applications : base + runtime + app bundles
# 'enable_bolt_apps' is used to remove the runtimes in that case to reduce the rootfs size.

#Generic components
RDEPENDS:${PN} = " \
bluetooth-core \
bluetooth-mgr \
breakpad-wrapper \
cimplog \
commonutilities \
ctrlm-main \
dbus \
devicesettings \
dobby \
dobby-thunderplugin \
entservices-apis \
entservices-appgateway \
entservices-avinput \
entservices-avoutput \
entservices-connectivity \
entservices-devicediagnostics \
entservices-deviceinfo \
entservices-devicesettings \
entservices-displayinfo \
entservices-displaysettings \
entservices-firmwaredownload \
entservices-firmwareupdate \
entservices-framerate \
entservices-frontpanel \
entservices-hdcpprofile \
entservices-hdmicecsink \
entservices-hdmicecsource \
entservices-infra \
entservices-maintenancemanager \
entservices-mediaanddrm \
entservices-monitor \
entservices-ocicontainer \
entservices-opencdmi \
entservices-peripherals \
entservices-persistentstore \
entservices-playerinfo \
entservices-powermanager \
entservices-rdkappmanagers \
entservices-remotecontrol \
entservices-resourcemanager \
entservices-runtime \
entservices-screencapture \
entservices-sharedstorage \
entservices-systemservices \
entservices-telemetry \
entservices-usbdevice \
entservices-usbmassstorage \
entservices-userpreferences \
entservices-usersettings \
entservices-voicecontrol \
entservices-warehouse \
entservices-xcast \
hdmicec \
iarmbus \
libsyswrapper \
libunpriv \
memcr \
openssl \
protobuf \
rbus \
${@bb.utils.contains('DISTRO_FEATURES', 'enable_bolt_apps', '', 'rdk-browserlauncher', d)} \
rdk-logger \
rdkcertconfig \
rdkfwupgrader \
rdkwindowmanager \
rfc \
${@bb.utils.contains('DISTRO_FEATURES', 'enable_rialto','rialto-client rialto-server rialto-servermanager rialto-gstreamer rialto-ocdm', '', d) } \
sysint \
systemd \
systimemgr \
telemetry \
thunderjs \
trower-base64 \
wdmp-c \
wpeframework \
wpeframework-clientlibraries \
wpeframework-extensions \
wpeframework-ui \
${@bb.utils.contains('DISTRO_FEATURES', 'enable_bolt_apps', '', 'wpe-webkit', d)} \
entservices-tools \
entservices-helpers \
"

RDEPENDS:${PN}:append = " \
xdial \
networkmanager-plugin \
networkmanager \
rdkwpasupplicantconfig \
iarmmgrs \
libchronyctl \
systimemgrfactory \
systimemgrinetrface \
thunder-plugin-activator \
thunderstartupservices \
rdkversion \
wpeframework-ocdm-playready-rdk \
wpeframework-ocdm-widevine \
entservices-cryptography \
gst-plugins-rdk \
breakpad-wrapper \
tr69hostif \
dropbear \
${@bb.utils.contains('DISTRO_FEATURES', 'sceneset', " sceneset ", "", d)} \
virtual/ca-certificates-trust-store \
iarm-event-sender \
rdk-gstreamer-utils \
logrotate \
tzdata \
"
