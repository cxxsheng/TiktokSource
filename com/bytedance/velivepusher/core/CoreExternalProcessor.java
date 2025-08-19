package com.bytedance.velivepusher.core;

import X.C1IM7;

/* loaded from: classes49.dex */
public class CoreExternalProcessor {
    public C1IM7 mProcessor;

    public void setGLTextureExternalProcessor(C1IM7 c1im7) {
        this.mProcessor = c1im7;
    }

    private int jni_process(int i, int i2, int i3, float[] fArr, boolean z) {
        C1IM7 c1im7 = this.mProcessor;
        if (c1im7 != null) {
            return c1im7.LIZ(i, fArr, z);
        }
        return -1;
    }
}
