package com.bytedance.android.livesdk.player.surfacecontrol;

import X.C907340Zbt;
import X.SurfaceHolderCallbackC907320Zbr;
import android.os.Build;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlCompat;
import com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlRender;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class SurfaceControlRender {
    public static final /* synthetic */ int LJIIJJI = 0;
    public volatile SurfaceControlCompat LIZ;
    public WeakReference<SurfaceView> LIZIZ;
    public int LJ;
    public int LJFF;
    public int LJIIIIZZ;
    public final C907340Zbt LIZJ = new C907340Zbt();
    public int LIZLLL = 1;
    public final SurfaceHolderCallbackC907320Zbr LJI = new SurfaceHolder.Callback() { // from class: X.0Zbr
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
            SurfaceControlRender surfaceControlRender;
            WeakReference<SurfaceView> weakReference;
            SurfaceView surfaceView2;
            SurfaceView surfaceView3;
            Intrinsics.checkNotNullParameter(holder, "holder");
            WeakReference<SurfaceView> weakReference2 = this.a.LIZIZ;
            if (weakReference2 != null && (surfaceView = weakReference2.get()) != null && (holder2 = surfaceView.getHolder()) != null) {
                WeakReference<SurfaceView> weakReference3 = this.a.LIZIZ;
                SurfaceHolder holder3 = null;
                if (weakReference3 != null && (surfaceView3 = weakReference3.get()) != null) {
                    holder3 = surfaceView3.getHolder();
                }
                if (Intrinsics.areEqual(holder2, holder3) && (weakReference = (surfaceControlRender = this.a).LIZIZ) != null && (surfaceView2 = weakReference.get()) != null) {
                    surfaceControlRender.LJ(surfaceView2);
                }
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder holder) {
            SurfaceHolder holder2;
            SurfaceView surfaceView;
            Intrinsics.checkNotNullParameter(holder, "holder");
            this.a.getClass();
            WeakReference<SurfaceView> weakReference = this.a.LIZIZ;
            if (weakReference != null && (surfaceView = weakReference.get()) != null) {
                holder2 = surfaceView.getHolder();
            } else {
                holder2 = null;
            }
            if (Intrinsics.areEqual(holder2, holder)) {
                this.a.getClass();
                SurfaceControlRender surfaceControlRender = this.a;
                SurfaceControlCompat surfaceControlCompat = surfaceControlRender.LIZ;
                if (surfaceControlCompat != null) {
                    SurfaceControlCompat.Transaction transactionLIZ = surfaceControlRender.LIZJ.LIZ();
                    transactionLIZ.LIZIZ(surfaceControlCompat, null);
                    transactionLIZ.LJI(surfaceControlCompat, false);
                    transactionLIZ.LIZ();
                    surfaceControlRender.LIZJ.LIZIZ(transactionLIZ);
                    return;
                }
                return;
            }
            WeakReference<SurfaceView> weakReference2 = this.a.LIZIZ;
            if (weakReference2 != null && weakReference2.get() != null) {
                return;
            }
            this.a.getClass();
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) throws SecurityException {
            SurfaceView surfaceView;
            SurfaceHolder holder2;
            SurfaceControlRender surfaceControlRender;
            WeakReference<SurfaceView> weakReference;
            SurfaceView surfaceView2;
            Intrinsics.checkNotNullParameter(holder, "holder");
            SurfaceControlRender surfaceControlRender2 = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("surfaceChanged: ");
            sb.append(i);
            sb.append(' ');
            sb.append(i2);
            sb.append(' ');
            sb.append(i3);
            String msg = StringBuilderCache.release(sb);
            surfaceControlRender2.getClass();
            Intrinsics.checkNotNullParameter(msg, "msg");
            WeakReference<SurfaceView> weakReference2 = this.a.LIZIZ;
            if (weakReference2 != null && (surfaceView = weakReference2.get()) != null && (holder2 = surfaceView.getHolder()) != null) {
                WeakReference<SurfaceView> weakReference3 = this.a.LIZIZ;
                SurfaceHolder holder3 = null;
                if (weakReference3 != null && (surfaceView2 = weakReference3.get()) != null) {
                    holder3 = surfaceView2.getHolder();
                }
                if (Intrinsics.areEqual(holder2, holder3) && (weakReference = (surfaceControlRender = this.a).LIZIZ) != null && weakReference.get() != null) {
                    surfaceControlRender.LIZ();
                }
            }
        }
    };
    public final SurfaceControlCompat.Transaction LJII = new SurfaceControlCompat.Transaction();
    public int LJIIIZ = -1;
    public final Object LJIIJ = new Object();

    public final void LIZ() throws SecurityException {
        WeakReference<SurfaceView> weakReference;
        SurfaceView surfaceView;
        SurfaceControlCompat surfaceControlCompat = this.LIZ;
        if (surfaceControlCompat != null && (weakReference = this.LIZIZ) != null && (surfaceView = weakReference.get()) != null && this.LJ > 0 && this.LJFF > 0) {
            int i = this.LIZLLL;
            if (i == 2) {
                int width = surfaceView.getWidth();
                float f = (width * 1.0f) / this.LJ;
                float height = (surfaceView.getHeight() * 1.0f) / this.LJFF;
                SurfaceControlCompat.Transaction transactionLIZ = this.LIZJ.LIZ();
                if (Build.VERSION.SDK_INT >= 33) {
                    transactionLIZ.LJFF(surfaceControlCompat, f, height);
                }
                transactionLIZ.LIZ();
                this.LIZJ.LIZIZ(transactionLIZ);
                return;
            }
            if (i != 1) {
                return;
            }
            SurfaceControlCompat.Transaction transactionLIZ2 = this.LIZJ.LIZ();
            transactionLIZ2.LIZLLL(surfaceControlCompat, surfaceView.getWidth(), surfaceView.getHeight());
            transactionLIZ2.LIZ();
        }
    }

    public final void LIZJ() {
        SurfaceView surfaceView;
        SurfaceHolder holder;
        synchronized (this.LJIIJ) {
            SurfaceControlCompat surfaceControlCompat = this.LIZ;
            if (surfaceControlCompat != null) {
                SurfaceControlCompat.Transaction transactionLIZ = this.LIZJ.LIZ();
                transactionLIZ.LIZIZ(surfaceControlCompat, null);
                transactionLIZ.LJI(surfaceControlCompat, false);
                transactionLIZ.LIZ();
                this.LIZJ.LIZIZ(transactionLIZ);
            }
            this.LJIIIIZZ = 0;
            SurfaceControlCompat surfaceControlCompat2 = this.LIZ;
            if (surfaceControlCompat2 != null) {
                surfaceControlCompat2.LIZ.release();
            }
            this.LIZ = null;
            C907340Zbt c907340Zbt = this.LIZJ;
            while (true) {
                SurfaceControlCompat.Transaction transaction = (SurfaceControlCompat.Transaction) c907340Zbt.LIZ.acquire();
                if (transaction == null) {
                    break;
                } else {
                    transaction.LIZ.close();
                }
            }
            WeakReference<SurfaceView> weakReference = this.LIZIZ;
            if (weakReference != null && (surfaceView = weakReference.get()) != null && (holder = surfaceView.getHolder()) != null) {
                holder.removeCallback(this.LJI);
            }
            WeakReference<SurfaceView> weakReference2 = this.LIZIZ;
            if (weakReference2 != null) {
                weakReference2.clear();
            }
        }
    }

    public static int LIZIZ(int i) {
        if (i == 6) {
            return 147193856;
        }
        if (i == 4) {
            return 281280512;
        }
        if (i == 2) {
            return 281149440;
        }
        if (i >= 65536) {
            int i2 = (i >>> 16) & 63;
            int i3 = (i >>> 22) & 31;
            int i4 = (i >>> 27) & 7;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("covertDataSpace pack:");
            sb.append(i);
            sb.append(",standard:");
            sb.append(i2);
            sb.append(" transfer:");
            sb.append(i3);
            sb.append(" range:");
            sb.append(i4);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (i3 != 6 && i3 != 7) {
                return i;
            }
            return (i2 << 16) | ((i3 + 1) << 22) | (i4 << 27);
        }
        return 281083904;
    }

    public final void LJ(SurfaceView surfaceView) {
        SurfaceView surfaceView2;
        SurfaceHolder holder;
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        SurfaceControlCompat surfaceControlCompat = this.LIZ;
        if (surfaceControlCompat != null) {
            WeakReference<SurfaceView> weakReference = this.LIZIZ;
            if (weakReference != null && (surfaceView2 = weakReference.get()) != null && (holder = surfaceView2.getHolder()) != null) {
                holder.removeCallback(this.LJI);
            }
            this.LIZIZ = new WeakReference<>(surfaceView);
            surfaceView.getHolder().removeCallback(this.LJI);
            SurfaceHolder holder2 = surfaceView.getHolder();
            SurfaceHolderCallbackC907320Zbr surfaceHolderCallbackC907320Zbr = this.LJI;
            if (surfaceHolderCallbackC907320Zbr != null) {
                CallbackContextCarrier.captureAndSet(surfaceHolderCallbackC907320Zbr);
            }
            holder2.addCallback(surfaceHolderCallbackC907320Zbr);
            SurfaceControlCompat.Transaction transactionLIZ = this.LIZJ.LIZ();
            transactionLIZ.LIZIZ(surfaceControlCompat, surfaceView.getSurfaceControl());
            transactionLIZ.LJI(surfaceControlCompat, true);
            if (surfaceControlCompat.LIZ.isValid()) {
                transactionLIZ.LIZ.setLayer(surfaceControlCompat.LIZ, 1);
            }
            if (this.LIZLLL == 1) {
                transactionLIZ.LIZLLL(surfaceControlCompat, surfaceView.getWidth(), surfaceView.getHeight());
            }
            transactionLIZ.LIZ();
            this.LIZJ.LIZIZ(transactionLIZ);
            TimonTransmit.android_view_View_post(surfaceView, new Runnable() { // from class: X.0Zbv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws SecurityException {
                    this.a.LIZ();
                }
            });
        }
    }

    public final void LIZLLL(int i, int i2) throws SecurityException {
        SurfaceControlCompat surfaceControlCompat;
        int i3 = this.LJ;
        if (this.LJFF != i2 || i3 != i) {
            this.LJ = i;
            this.LJFF = i2;
            LIZ();
            if (this.LIZLLL == 2 && (surfaceControlCompat = this.LIZ) != null) {
                SurfaceControlCompat.Transaction transactionLIZ = this.LIZJ.LIZ();
                transactionLIZ.LIZLLL(surfaceControlCompat, i, i2);
                transactionLIZ.LIZ();
                this.LIZJ.LIZIZ(transactionLIZ);
            }
        }
    }
}
