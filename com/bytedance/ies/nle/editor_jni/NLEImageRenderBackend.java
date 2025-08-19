package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum NLEImageRenderBackend {
    SKIA(0),
    VEIMAGE(1),
    VEEDITOR(2),
    FAKE(3);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEImageRenderBackend swigToEnum(int i) {
        NLEImageRenderBackend[] nLEImageRenderBackendArr = (NLEImageRenderBackend[]) NLEImageRenderBackend.class.getEnumConstants();
        if (i < nLEImageRenderBackendArr.length && i >= 0) {
            NLEImageRenderBackend nLEImageRenderBackend = nLEImageRenderBackendArr[i];
            if (nLEImageRenderBackend.swigValue == i) {
                return nLEImageRenderBackend;
            }
        }
        for (NLEImageRenderBackend nLEImageRenderBackend2 : nLEImageRenderBackendArr) {
            if (nLEImageRenderBackend2.swigValue == i) {
                return nLEImageRenderBackend2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEImageRenderBackend.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEImageRenderBackend() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEImageRenderBackend(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEImageRenderBackend(NLEImageRenderBackend nLEImageRenderBackend) {
        int i = nLEImageRenderBackend.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
