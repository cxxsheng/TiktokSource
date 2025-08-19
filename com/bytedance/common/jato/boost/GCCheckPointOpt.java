package com.bytedance.common.jato.boost;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes47.dex */
public class GCCheckPointOpt {
    public static native void SetDisableReclaimPhaseCheckPoint();

    public static native void SetDisableSharedModeCheckPoint();

    static {
        JatoNativeLoader.loadLibrary();
    }
}
