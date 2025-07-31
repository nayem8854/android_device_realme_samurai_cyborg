package vendor.oplus.aidl.syshelper;

import vendor.oplus.aidl.syshelper.IUdfpsCallback;

@VintfStability
interface IUdfpsHelper {
    boolean getTouchStatus();
    void registerCallback(in IUdfpsCallback cb);
    void unregisterCallback(in IUdfpsCallback cb);
}
