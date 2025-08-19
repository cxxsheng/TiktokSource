package com.ss.ttm.player;

import X.HandlerThreadC1784780wR7;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes30.dex */
public final class DummySurface extends Surface {
    public static int g;
    public static int h;
    public static final ConcurrentLinkedQueue<DummySurface> i = new ConcurrentLinkedQueue<>();
    public static volatile boolean j = false;
    public static volatile int k = 0;
    public final boolean a;
    public final HandlerThreadC1784780wR7 b;
    public boolean c;
    public volatile boolean d;
    public boolean e;
    public boolean f;

    /* JADX WARN: Removed duplicated region for block: B:48:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    @Override // android.view.Surface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void release() {
        /*
            r5 = this;
            boolean r0 = com.ss.ttm.player.DummySurface.j
            r3 = 2
            r4 = 0
            r2 = 1
            if (r0 == 0) goto L21
            java.util.concurrent.ConcurrentLinkedQueue<com.ss.ttm.player.DummySurface> r0 = com.ss.ttm.player.DummySurface.i
            int r0 = r0.size()
            if (r0 > r3) goto L21
            boolean r0 = r5.a
            if (r0 != 0) goto L21
            boolean r0 = r5.isValid()
            if (r0 == 0) goto L21
            int r0 = com.ss.ttm.player.DummySurface.k
            if (r0 != r2) goto L28
            boolean r0 = r5.e
            if (r0 == 0) goto L28
        L21:
            super.release()
            X.0wR7 r1 = r5.b
            monitor-enter(r1)
            goto L5b
        L28:
            int r0 = com.ss.ttm.player.DummySurface.k
            if (r0 != r3) goto L31
            boolean r0 = r5.f
            if (r0 == 0) goto L31
            goto L21
        L31:
            int r1 = com.ss.ttm.player.DummySurface.k
            r0 = 3
            if (r1 != r0) goto L46
            boolean r0 = r5.e
            if (r0 == 0) goto L46
            int r0 = com.ss.ttm.player.DummySurface.g
            int r0 = r0 + 1
            com.ss.ttm.player.DummySurface.g = r0
            if (r0 < r2) goto L70
            useCaches(r4)
            goto L21
        L46:
            int r1 = com.ss.ttm.player.DummySurface.k
            r0 = 4
            if (r1 != r0) goto L70
            boolean r0 = r5.f
            if (r0 == 0) goto L70
            int r0 = com.ss.ttm.player.DummySurface.h
            int r0 = r0 + 1
            com.ss.ttm.player.DummySurface.h = r0
            if (r0 < r2) goto L70
            useCaches(r4)
            goto L21
        L5b:
            boolean r0 = r5.c     // Catch: java.lang.Throwable -> L6d
            if (r0 != 0) goto L6b
            X.0wR7 r0 = r5.b     // Catch: java.lang.Throwable -> L6d
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = r0.c     // Catch: java.lang.Throwable -> L6d
            r0.getClass()
            r0.sendEmptyMessage(r3)     // Catch: java.lang.Throwable -> L6d
            r5.c = r2     // Catch: java.lang.Throwable -> L6d
        L6b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L6d
            return
        L6d:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L6d
            throw r0
        L70:
            boolean r0 = r5.d
            if (r0 != 0) goto L7b
            java.util.concurrent.ConcurrentLinkedQueue<com.ss.ttm.player.DummySurface> r0 = com.ss.ttm.player.DummySurface.i
            r0.add(r5)
            r5.d = r2
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.DummySurface.release():void");
    }

    public static void useCaches(boolean z) {
        j = z;
        k = 0;
        if (j) {
            return;
        }
        while (true) {
            ConcurrentLinkedQueue<DummySurface> concurrentLinkedQueue = i;
            if (!concurrentLinkedQueue.isEmpty()) {
                DummySurface dummySurfacePoll = concurrentLinkedQueue.poll();
                if (dummySurfacePoll != null) {
                    dummySurfacePoll.release();
                }
            } else {
                return;
            }
        }
    }

    public DummySurface(HandlerThreadC1784780wR7 handlerThreadC1784780wR7, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = handlerThreadC1784780wR7;
        this.a = z;
    }
}
