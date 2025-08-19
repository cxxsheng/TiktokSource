package com.bytedance.common.jato.util;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes3.dex */
public class ArtVersion {
    public static native int getVersion();

    static {
        JatoNativeLoader.loadLibrary();
    }
}
