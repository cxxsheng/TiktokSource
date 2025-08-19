package com.ss.android.ttve.log;

import X.C1765550vw6;
import com.ss.android.ttve.nativePort.TECodecNativeLibsLoader;

/* loaded from: classes30.dex */
public class TELog2ClientInvoker {
    public static native void nativeInit();

    public static native void nativeSetIsToLogcat(boolean z);

    static {
        synchronized (TECodecNativeLibsLoader.class) {
            TECodecNativeLibsLoader.LIZJ();
        }
    }

    public static boolean onNativeCallback_checkJni(byte[] bArr) {
        if (bArr != null) {
            bArr[0] = 1;
            return true;
        }
        C1765550vw6.LIZ(4, "onCheckJni data is null");
        return false;
    }

    public static void onNativeCallback_logToLocal(int i, String str) {
        C1765550vw6.LIZ(i, str);
    }
}
