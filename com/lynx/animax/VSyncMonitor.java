package com.lynx.animax;

import android.view.Choreographer;
import com.lynx.animax.VSyncMonitor;

/* loaded from: classes48.dex */
public class VSyncMonitor {
    public static native void nativeInvokeCallback(long j, long j2);

    public static void requestVSync(final long j) {
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.1GLl
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j2) {
                VSyncMonitor.LIZ(j, j2);
            }
        });
    }

    public static void LIZ(long j, long j2) {
        nativeInvokeCallback(j, j2);
    }
}
