package org.ifaa.android.manager;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.HwBinder;
import android.os.HwBlob;
import android.os.HwParcel;
import android.os.IBinder;
import android.os.IHwBinder;
import android.os.RemoteException;
import android.util.Slog;
import java.util.ArrayList;
import java.util.Arrays;

public class IFAAService extends Service {
    private static final boolean DEBUG = false;
    private static final String TAG = "IFAAService";

    private final IBinder mIFAABinder = new IIFAAService.Stub() {
        private static final String INTERFACE_DESCRIPTOR =
                "vendor.oplus.hardware.biometrics.fingerprintpay@1.0::IFingerprintPay";
        private static final String SERVICE_NAME =
                "vendor.oplus.hardware.biometrics.fingerprintpay@1.0::IFingerprintPay";

        private static final int CODE_PROCESS_CMD = 7;

        private IHwBinder mService;

        @Override
        public byte[] processCmd_v2(byte[] param) {
            // Use checkCallingPermission() (not checkCallingOrSelfPermission()):
            // this process runs in the system UID (sharedUserId android.uid.system),
            // so "or self" would always grant the normal-level USE_FINGERPRINT
            // permission and the guard would never reject anyone.
            if (IFAAService.this.checkCallingPermission(android.Manifest.permission.USE_FINGERPRINT)
                    != android.content.pm.PackageManager.PERMISSION_GRANTED) {
                Slog.e(TAG, "processCmd_v2 permission denied, caller pid="
                        + android.os.Binder.getCallingPid()
                        + " uid=" + android.os.Binder.getCallingUid());
                return null;
            }
            if (param == null) {
                if (DEBUG) Slog.e(TAG, "param is null");
                return null;
            }
            HwParcel reply = new HwParcel();
            try {
                if (mService == null) {
                    mService = HwBinder.getService(SERVICE_NAME, "default");
                }
                if (mService != null) {
                    HwParcel data = new HwParcel();
                    data.writeInterfaceToken(INTERFACE_DESCRIPTOR);
                    ArrayList arrayList = new ArrayList(Arrays.asList(HwBlob.wrapArray(param)));
                    data.writeInt8Vector(arrayList);
                    data.writeInt32(arrayList.size());
                    mService.transact(CODE_PROCESS_CMD, data, reply, 0);
                    reply.verifySuccess();
                    data.releaseTemporaryStorage();
                    ArrayList readInt8Vector = reply.readInt8Vector();
                    int size = readInt8Vector.size();
                    byte[] result = new byte[size];
                    for (int i = 0; i < size; i++) {
                        result[i] = ((Byte) readInt8Vector.get(i)).byteValue();
                    }
                    return result;
                }
            } catch (RemoteException e) {
                if (DEBUG) Slog.e(TAG, "transact failed. " + e);
            } finally {
                reply.release();
            }
            if (DEBUG) Slog.e(TAG, "processCmdV2, return null");
            return null;
        }
    };

    @Override
    public IBinder onBind(Intent intent) {
        return mIFAABinder;
    }
}