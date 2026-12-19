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
cimplog \
commonutilities \
ctrlm-headers \
ctrlm-main \
devicesettings \
dobby \
dobby-thunderplugin \
entservices-apis \
entservices-appgateway \
entservices-rdkappmanagers \
entservices-avinput \
entservices-avpoutput \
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
rdkwindowmanager \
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
entservices-xcast \
hdmicec \
iarmbus \
libsyswrapper \
libunpriv \
memcr \
rbus \
rdkcertconfig \
rdkfwupgrader \
rdk-logger \
rfc \
sysint \
systimemgr \
telemetry \
thunderjs \
wdmp-c \
wpeframework \
wpeframework-clientlibraries \
wpeframework-extensions \
wpeframework-ui \
${@bb.utils.contains('DISTRO_FEATURES', 'enable_bolt_apps', '', 'wpe-webkit ', d)} \
${@bb.utils.contains('DISTRO_FEATURES', 'enable_rialto','rialto-client rialto-server rialto-servermanager rialto-gstreamer rialto-ocdm', '', d) } \
"

# Core OSS components
RDEPENDS:${PN}:append = " \
bluez5 \
dbus \
openssl \
protobuf \
systemd \
trower-base64 \
wayland \
"
