package com.lynx.canvas;

import com.lynx.canvas.KryptonFrameService;
import com.lynx.canvas.KryptonVSyncMonitor;
import java.lang.ref.WeakReference;

/* loaded from: classes30.dex */
public class KryptonVSyncMonitor {
    public final WeakReference<KryptonApp> LIZ;

    public static native void nativeOnBeforeVSyncEndTrigger(long j, long j2);

    public static native void nativeOnVSyncTrigger(long j, long j2);

    public KryptonVSyncMonitor(KryptonApp kryptonApp) {
        this.LIZ = new WeakReference<>(kryptonApp);
    }

    public void registerBeforeAnimationEnd(final long j) {
        KryptonFrameService kryptonFrameService;
        KryptonApp kryptonApp = this.LIZ.get();
        if (kryptonApp == null || (kryptonFrameService = (KryptonFrameService) kryptonApp.LIZIZ(KryptonFrameService.class)) == null) {
            return;
        }
        kryptonFrameService.registerBeforeVSyncEndListener(new KryptonFrameService.FrameCallback() { // from class: X.0wdH
            @Override // com.lynx.canvas.KryptonFrameService.FrameCallback
            public final void doFrame(long j2) {
                KryptonVSyncMonitor.nativeOnBeforeVSyncEndTrigger(j, j2);
            }
        });
    }

    public void requestVSync(final long j) {
        KryptonFrameService kryptonFrameService;
        KryptonApp kryptonApp = this.LIZ.get();
        if (kryptonApp == null || (kryptonFrameService = (KryptonFrameService) kryptonApp.LIZIZ(KryptonFrameService.class)) == null) {
            return;
        }
        kryptonFrameService.requestVSync(new KryptonFrameService.FrameCallback() { // from class: X.0wdG
            @Override // com.lynx.canvas.KryptonFrameService.FrameCallback
            public final void doFrame(long j2) {
                KryptonVSyncMonitor.nativeOnVSyncTrigger(j, j2);
            }
        });
    }
}
