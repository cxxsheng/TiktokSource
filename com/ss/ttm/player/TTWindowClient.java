package com.ss.ttm.player;

import X.C0IMC;
import android.view.Surface;

/* loaded from: classes48.dex */
public class TTWindowClient implements C0IMC {
    private native long nativeCreateWindow(Surface surface, TTWindowClient tTWindowClient);

    private native void nativeOnNewWindowAvailable(long j, long j2);

    private native void nativeOnWindowChanged(long j, int i, int i2, int i3);

    private native void nativeOnWindowDestroyed(long j);

    private native void nativeSetWindowUsage(long j, int i);

    private native void nativeWindowBindPlayer(long j, long j2);

    private native void nativeWindowHandleIncRef(long j);
}
