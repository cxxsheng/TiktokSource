package com.ss.android.ttve.common;

import com.ss.android.ttve.nativePort.TECodecNativeLibsLoader;

/* loaded from: classes30.dex */
public class TECloudCtrlInvoker {
    private native int nativeVerifyJson(byte[] bArr, byte[] bArr2);

    static {
        TECodecNativeLibsLoader.LIZJ();
    }

    public final boolean LIZ(String str, String str2) {
        if (str.isEmpty() || str2.isEmpty() || nativeVerifyJson(str.getBytes(), str2.getBytes()) != 0) {
            return false;
        }
        return true;
    }
}
