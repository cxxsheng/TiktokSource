package com.hihonor.android.security.securecamera;

import android.content.Context;
import android.view.Surface;

/* loaded from: classes49.dex */
public class SecureCamera {

    public interface InfoCallback {
        void onReceiveCameraInfo(int i, int i2, byte[] bArr);
    }

    public void stopService() {
        throw new RuntimeException("Stub!");
    }

    public SecureCamera() {
        throw new RuntimeException("Stub!");
    }

    public static SecureCamera getSecureCamera(Context context) {
        throw new RuntimeException("Stub!");
    }

    public int setCameraState(int i, byte[] bArr) {
        throw new RuntimeException("Stub!");
    }

    public int startService(SecureCameraConfig secureCameraConfig, InfoCallback infoCallback, Surface surface) {
        throw new RuntimeException("Stub!");
    }
}
