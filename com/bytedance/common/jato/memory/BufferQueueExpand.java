package com.bytedance.common.jato.memory;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes49.dex */
public class BufferQueueExpand {
    public static native boolean doCodecInputBufferQueueExpandOpt(int i);

    static {
        JatoNativeLoader.loadLibrary();
    }
}
