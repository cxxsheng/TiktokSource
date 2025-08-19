package com.lynx.canvas;

import com.lynx.canvas.CanvasVSyncMonitor;
import com.lynx.canvas.KryptonFrameService;

/* loaded from: classes30.dex */
public class CanvasVSyncMonitor {
    public KryptonFrameService LIZ;

    public static native void nativeOnVSync(long j, long j2);

    public void requestVSync(final long j) {
        KryptonFrameService kryptonFrameService = this.LIZ;
        if (kryptonFrameService != null) {
            kryptonFrameService.requestVSync(new KryptonFrameService.FrameCallback() { // from class: X.0wdF
                @Override // com.lynx.canvas.KryptonFrameService.FrameCallback
                public final void doFrame(long j2) {
                    CanvasVSyncMonitor.LIZ(j, j2);
                }
            });
        }
    }

    public static void LIZ(long j, long j2) {
        nativeOnVSync(j, j2);
    }
}
