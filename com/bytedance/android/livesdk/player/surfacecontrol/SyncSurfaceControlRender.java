package com.bytedance.android.livesdk.player.surfacecontrol;

import X.C907350Zbu;
import X.SurfaceHolderCallbackC907330Zbs;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlCompat;
import com.bytedance.android.livesdk.player.surfacecontrol.SyncSurfaceControlRender;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class SyncSurfaceControlRender {
    public static final /* synthetic */ int LJIILIIL = 0;
    public volatile SurfaceControlCompat LIZ;
    public Surface LIZIZ;
    public WeakReference<SurfaceView> LIZJ;
    public int LJFF;
    public int LJI;
    public int LJIIIZ;
    public boolean LJIIL;
    public final C907350Zbu LIZLLL = new C907350Zbu();
    public int LJ = 1;
    public final SurfaceHolderCallbackC907330Zbs LJII = new SurfaceHolder.Callback() { // from class: X.0Zbs
        public AsyncContext _async_context;

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(surfaceHolder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public final void LIZ(SurfaceHolder holder) {
            SurfaceView surfaceView;
            SurfaceHolder holder2;
            SyncSurfaceControlRender syncSurfaceControlRender;
            WeakReference<SurfaceView> weakReference;
            SurfaceView surfaceView2;
            SurfaceView surfaceView3;
            Intrinsics.checkNotNullParameter(holder, "holder");
            WeakReference<SurfaceView> weakReference2 = this.a.LIZJ;
            if (weakReference2 != null && (surfaceView = weakReference2.get()) != null && (holder2 = surfaceView.getHolder()) != null) {
                WeakReference<SurfaceView> weakReference3 = this.a.LIZJ;
                SurfaceHolder holder3 = null;
                if (weakReference3 != null && (surfaceView3 = weakReference3.get()) != null) {
                    holder3 = surfaceView3.getHolder();
                }
                if (Intrinsics.areEqual(holder2, holder3) && (weakReference = (syncSurfaceControlRender = this.a).LIZJ) != null && (surfaceView2 = weakReference.get()) != null) {
                    syncSurfaceControlRender.LJIIIIZZ(surfaceView2);
                }
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder holder) {
            SurfaceView surfaceView;
            Intrinsics.checkNotNullParameter(holder, "holder");
            this.a.getClass();
            WeakReference<SurfaceView> weakReference = this.a.LIZJ;
            SurfaceHolder holder2 = null;
            if (weakReference != null && (surfaceView = weakReference.get()) != null) {
                holder2 = surfaceView.getHolder();
            }
            if (Intrinsics.areEqual(holder2, holder)) {
                SyncSurfaceControlRender syncSurfaceControlRender = this.a;
                if (syncSurfaceControlRender.LJIIL) {
                    syncSurfaceControlRender.LJFF();
                    this.a.getClass();
                    return;
                } else {
                    syncSurfaceControlRender.LJ();
                    return;
                }
            }
            WeakReference<SurfaceView> weakReference2 = this.a.LIZJ;
            if (weakReference2 != null && weakReference2.get() != null) {
                return;
            }
            SyncSurfaceControlRender syncSurfaceControlRender2 = this.a;
            if (!syncSurfaceControlRender2.LJIIL) {
                return;
            }
            syncSurfaceControlRender2.LJFF();
            this.a.getClass();
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
            SurfaceView surfaceView;
            SurfaceHolder holder2;
            SyncSurfaceControlRender syncSurfaceControlRender;
            WeakReference<SurfaceView> weakReference;
            SurfaceView surfaceView2;
            Intrinsics.checkNotNullParameter(holder, "holder");
            SyncSurfaceControlRender syncSurfaceControlRender2 = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("surfaceChanged: ");
            sb.append(i);
            sb.append(' ');
            sb.append(i2);
            sb.append(' ');
            sb.append(i3);
            String msg = StringBuilderCache.release(sb);
            syncSurfaceControlRender2.getClass();
            Intrinsics.checkNotNullParameter(msg, "msg");
            WeakReference<SurfaceView> weakReference2 = this.a.LIZJ;
            if (weakReference2 != null && (surfaceView = weakReference2.get()) != null && (holder2 = surfaceView.getHolder()) != null) {
                WeakReference<SurfaceView> weakReference3 = this.a.LIZJ;
                SurfaceHolder holder3 = null;
                if (weakReference3 != null && (surfaceView2 = weakReference3.get()) != null) {
                    holder3 = surfaceView2.getHolder();
                }
                if (Intrinsics.areEqual(holder2, holder3) && (weakReference = (syncSurfaceControlRender = this.a).LIZJ) != null && weakReference.get() != null) {
                    syncSurfaceControlRender.LIZ();
                }
            }
        }
    };
    public final SurfaceControlCompat.Transaction LJIIIIZZ = new SurfaceControlCompat.Transaction();
    public int LJIIJ = -1;
    public final Object LJIIJJI = new Object();

    public final SurfaceControl LIZLLL() {
        SurfaceControlCompat surfaceControlCompat = this.LIZ;
        if (surfaceControlCompat != null) {
            return surfaceControlCompat.LIZ;
        }
        return null;
    }

    public final SurfaceControl LIZIZ() {
        SurfaceView surfaceView;
        WeakReference<SurfaceView> weakReference = this.LIZJ;
        if (weakReference != null && (surfaceView = weakReference.get()) != null) {
            return surfaceView.getSurfaceControl();
        }
        return null;
    }

    public final void LJ() {
        synchronized (this.LJIIJJI) {
            SurfaceControlCompat surfaceControlCompat = this.LIZ;
            if (surfaceControlCompat != null) {
                SurfaceControlCompat.Transaction transactionLIZ = this.LIZLLL.LIZ();
                transactionLIZ.LIZIZ(surfaceControlCompat, null);
                transactionLIZ.LJI(surfaceControlCompat, false);
                transactionLIZ.LIZ();
                this.LIZLLL.LIZIZ(transactionLIZ);
            }
        }
    }

    public final void LJI() {
        SurfaceView surfaceView;
        SurfaceHolder holder;
        Surface surface;
        WeakReference<SurfaceView> weakReference = this.LIZJ;
        if (weakReference != null && (surfaceView = weakReference.get()) != null && (holder = surfaceView.getHolder()) != null && (surface = holder.getSurface()) != null && surface.isValid()) {
            this.LJIIL = true;
        } else {
            LJFF();
        }
    }

    public final void LIZ() {
        WeakReference<SurfaceView> weakReference;
        SurfaceView surfaceView;
        synchronized (this.LJIIJJI) {
            SurfaceControlCompat surfaceControlCompat = this.LIZ;
            if (surfaceControlCompat != null && (weakReference = this.LIZJ) != null && (surfaceView = weakReference.get()) != null && this.LJFF > 0 && this.LJI > 0) {
                int i = this.LJ;
                if (i == 2) {
                    int width = surfaceView.getWidth();
                    float f = (width * 1.0f) / this.LJFF;
                    float height = (surfaceView.getHeight() * 1.0f) / this.LJI;
                    SurfaceControlCompat.Transaction transactionLIZ = this.LIZLLL.LIZ();
                    if (Build.VERSION.SDK_INT >= 33) {
                        transactionLIZ.LJFF(surfaceControlCompat, f, height);
                    }
                    transactionLIZ.LIZ();
                    this.LIZLLL.LIZIZ(transactionLIZ);
                } else if (i == 1) {
                    SurfaceControlCompat.Transaction transactionLIZ2 = this.LIZLLL.LIZ();
                    transactionLIZ2.LIZLLL(surfaceControlCompat, surfaceView.getWidth(), surfaceView.getHeight());
                    transactionLIZ2.LIZ();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.Surface LIZJ() throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            r5 = this;
            com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlCompat r2 = r5.LIZ
            if (r2 == 0) goto L3e
            android.view.Surface r0 = r5.LIZIZ
            r3 = 1
            if (r0 == 0) goto L13
            r1 = 0
            boolean r0 = r0.isValid()
            if (r0 != r3) goto L11
            r1 = 1
        L11:
            if (r1 != 0) goto L3e
        L13:
            android.view.Surface r1 = new android.view.Surface
            android.view.SurfaceControl r0 = r2.LIZ
            r1.<init>(r0)
            r5.LIZIZ = r1
            java.lang.Class<android.view.Surface> r1 = android.view.Surface.class
            java.lang.String r0 = "mName"
            java.lang.reflect.Field r2 = r1.getDeclaredField(r0)     // Catch: java.lang.Exception -> L2f
            r2.setAccessible(r3)     // Catch: java.lang.Exception -> L2f
            android.view.Surface r1 = r5.LIZIZ     // Catch: java.lang.Exception -> L2f
            java.lang.String r0 = "surfaceControl"
            r2.set(r1, r0)     // Catch: java.lang.Exception -> L2f
            goto L3e
        L2f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.pl.sur1.syn18"
            java.lang.String r0 = "gsur"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L3e:
            android.view.Surface r0 = r5.LIZIZ
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.surfacecontrol.SyncSurfaceControlRender.LIZJ():android.view.Surface");
    }

    public final void LJFF() {
        SurfaceView surfaceView;
        SurfaceHolder holder;
        synchronized (this.LJIIJJI) {
            LJ();
            Surface surface = this.LIZIZ;
            if (surface != null) {
                surface.release();
            }
            this.LIZIZ = null;
            this.LJIIIZ = 0;
            SurfaceControlCompat surfaceControlCompat = this.LIZ;
            if (surfaceControlCompat != null) {
                surfaceControlCompat.LIZ.release();
            }
            this.LIZ = null;
            C907350Zbu c907350Zbu = this.LIZLLL;
            while (true) {
                SurfaceControlCompat.Transaction transaction = (SurfaceControlCompat.Transaction) c907350Zbu.LIZ.acquire();
                if (transaction == null) {
                    break;
                } else {
                    transaction.LIZ.close();
                }
            }
            WeakReference<SurfaceView> weakReference = this.LIZJ;
            if (weakReference != null && (surfaceView = weakReference.get()) != null && (holder = surfaceView.getHolder()) != null) {
                holder.removeCallback(this.LJII);
            }
            WeakReference<SurfaceView> weakReference2 = this.LIZJ;
            if (weakReference2 != null) {
                weakReference2.clear();
            }
            this.LJIIL = false;
        }
    }

    public final void LJIIIIZZ(SurfaceView surfaceView) {
        SurfaceView surfaceView2;
        SurfaceHolder holder;
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        synchronized (this.LJIIJJI) {
            SurfaceControlCompat surfaceControlCompat = this.LIZ;
            if (surfaceControlCompat != null) {
                WeakReference<SurfaceView> weakReference = this.LIZJ;
                if (weakReference != null && (surfaceView2 = weakReference.get()) != null && (holder = surfaceView2.getHolder()) != null) {
                    holder.removeCallback(this.LJII);
                }
                this.LIZJ = new WeakReference<>(surfaceView);
                surfaceView.getHolder().removeCallback(this.LJII);
                SurfaceHolder holder2 = surfaceView.getHolder();
                SurfaceHolderCallbackC907330Zbs surfaceHolderCallbackC907330Zbs = this.LJII;
                if (surfaceHolderCallbackC907330Zbs != null) {
                    CallbackContextCarrier.captureAndSet(surfaceHolderCallbackC907330Zbs);
                }
                holder2.addCallback(surfaceHolderCallbackC907330Zbs);
                SurfaceControlCompat.Transaction transactionLIZ = this.LIZLLL.LIZ();
                transactionLIZ.LIZIZ(surfaceControlCompat, surfaceView.getSurfaceControl());
                transactionLIZ.LJI(surfaceControlCompat, true);
                if (surfaceControlCompat.LIZ.isValid()) {
                    transactionLIZ.LIZ.setLayer(surfaceControlCompat.LIZ, 1);
                }
                if (this.LJ == 1) {
                    transactionLIZ.LIZLLL(surfaceControlCompat, surfaceView.getWidth(), surfaceView.getHeight());
                }
                transactionLIZ.LIZ();
                this.LIZLLL.LIZIZ(transactionLIZ);
                TimonTransmit.android_view_View_post(surfaceView, new Runnable() { // from class: X.0Zbw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ();
                    }
                });
            }
        }
    }

    public final void LJII(int i, int i2) {
        SurfaceControlCompat surfaceControlCompat;
        synchronized (this.LJIIJJI) {
            int i3 = this.LJFF;
            if (this.LJI != i2 || i3 != i) {
                this.LJFF = i;
                this.LJI = i2;
                LIZ();
                if (this.LJ == 2 && (surfaceControlCompat = this.LIZ) != null) {
                    SurfaceControlCompat.Transaction transactionLIZ = this.LIZLLL.LIZ();
                    transactionLIZ.LIZLLL(surfaceControlCompat, i, i2);
                    transactionLIZ.LIZ();
                    this.LIZLLL.LIZIZ(transactionLIZ);
                }
            }
        }
    }

    public final void LJIIIZ(HardwareBuffer hardwareBuffer, int i, int i2, int i3) {
        int i4;
        if (Build.VERSION.SDK_INT >= 33 && this.LIZ != null) {
            synchronized (this.LJIIJJI) {
                SurfaceControlCompat surfaceControlCompat = this.LIZ;
                if (surfaceControlCompat != null) {
                    SurfaceControlCompat.Transaction transaction = this.LJIIIIZZ;
                    transaction.LIZJ(surfaceControlCompat, hardwareBuffer);
                    if (this.LJIIJ != i3) {
                        if (i3 == 6) {
                            i4 = 147193856;
                        } else if (i3 == 4) {
                            i4 = 281280512;
                        } else if (i3 == 2) {
                            i4 = 281149440;
                        } else {
                            i4 = 281083904;
                        }
                        transaction.LJ(surfaceControlCompat, i4);
                        this.LJIIJ = i3;
                    }
                    transaction.LIZ();
                    LJII(i, i2);
                    this.LJIIIZ++;
                }
            }
        }
    }
}
