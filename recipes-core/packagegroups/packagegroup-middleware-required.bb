SUMMARY = "Packagegroup for required middleware components"
PACKAGE_ARCH = "${MIDDLEWARE_ARCH}"

LICENSE = "MIT"

inherit packagegroup

# For interim development and package deployment to test should be using pre release tags
PV = "8.7.3.1"

# PRs are preferred to be incremented during development stages for any updates in corresponding
#  contributing component revision intakes.
# With release prior to release, PV gets reset to production semver and PR gets reset to r0
PR = "r0"

#Required MW components
RDEPENDS:${PN} = " \
tts \
packager-headers \
entservices-tools \
entservices-helpers \
xdial \
networkmanager-plugin \
rdkwpasupplicantconfig \
iarmmgrs \
iarmbus-headers \
tr69hostif \
systimemgrfactory \
systimemgrinetrface \
libchronyctl \
thunder-plugin-activator \
thunderstartupservices \
rdkversion \
wpeframework-ocdm-playready-rdk \
wpeframework-ocdm-widevine \
entservices-cryptography \
gst-plugins-rdk \
iarm-event-sender \
"

# Required OSS components
RDEPENDS:${PN}:append = " \
dropbear \
breakpad-wrapper \
networkmanager \
virtual/ca-certificates-trust-store \
tzdata \
virtual/default-font \
"
