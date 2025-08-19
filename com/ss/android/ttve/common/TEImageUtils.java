package com.ss.android.ttve.common;

import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ttve.nativePort.TECodecNativeLibsLoader;

/* loaded from: classes30.dex */
public class TEImageUtils {
    public static native int nativeConvertFrame(VEFrame vEFrame, VEFrame vEFrame2, int i);

    static {
        TECodecNativeLibsLoader.LIZJ();
    }

    public static void LIZ(VEFrame vEFrame, VEFrame vEFrame2, VEFrame.Operation operation) {
        nativeConvertFrame(vEFrame, vEFrame2, operation.ordinal());
    }
}
