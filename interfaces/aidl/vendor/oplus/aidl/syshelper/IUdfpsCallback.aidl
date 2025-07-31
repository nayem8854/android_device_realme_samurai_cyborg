package vendor.oplus.aidl.syshelper;

@VintfStability
oneway interface IUdfpsCallback {
    void onUdfpsTouchStatusChanged(boolean down);
}
