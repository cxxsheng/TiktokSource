package com.lynx.skity;

import X.InterfaceC1101004Cf;

/* loaded from: classes12.dex */
public class SkityFunctorCanvas extends SkityCanvas implements InterfaceC1101004Cf {
    private native void nativeClearFrame(long j);

    private native long nativeCreateClient(long j);

    private native long nativeCreateInstance(int i);

    private native void nativeFlush(long j);

    public final long LIZ() {
        return nativeCreateClient(0L);
    }
}
