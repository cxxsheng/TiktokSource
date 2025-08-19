package com.lynx.canvas;

import X.InterfaceC1778670wHG;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.KryptonViewAdaptor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;

/* loaded from: classes30.dex */
public class KryptonViewAdaptor {
    public final SurfaceScaleMode LIZ;
    public WeakReference<InterfaceC1778670wHG> LIZIZ;
    public PlatformCanvasView LIZJ;
    public long LIZLLL;

    public native long nativeCreateSurface(Surface surface);

    public KryptonViewAdaptor(SurfaceScaleMode surfaceScaleMode) {
        this.LIZ = surfaceScaleMode;
    }

    public static KryptonViewAdaptor from(SurfaceView surfaceView) {
        return from(surfaceView, SurfaceScaleMode.SCALE_TO_FILL);
    }

    public void notifyLayoutUpdate(Rect rect) {
        if (this.LIZIZ.get() == null) {
            KryptonLLog.e("KryptonViewAdaptor", "ignore layout update, surfaceView has been released");
        } else {
            this.LIZJ.LIZJ(rect.right - rect.left, rect.bottom - rect.top, rect);
        }
    }

    public static KryptonViewAdaptor from(final SurfaceView surfaceView, SurfaceScaleMode surfaceScaleMode) {
        return LIZ(new InterfaceC1778670wHG() { // from class: X.0ZRM
            @Override // X.InterfaceC1778670wHG
            public final int getHeight() {
                return surfaceView.getHeight();
            }

            @Override // X.InterfaceC1778670wHG
            public final SurfaceHolder getHolder() {
                return surfaceView.getHolder();
            }

            @Override // X.InterfaceC1778670wHG
            public final int getWidth() {
                return surfaceView.getWidth();
            }

            @Override // X.InterfaceC1778670wHG
            public final float getDensity() {
                return surfaceView.getContext().getResources().getDisplayMetrics().density;
            }

            @Override // X.InterfaceC1778670wHG
            public final void LIZ(ViewOnTouchListenerC1778660wHF viewOnTouchListenerC1778660wHF) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(surfaceView, viewOnTouchListenerC1778660wHF);
            }
        }, surfaceScaleMode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0wHF] */
    public static KryptonViewAdaptor LIZ(final InterfaceC1778670wHG interfaceC1778670wHG, SurfaceScaleMode surfaceScaleMode) {
        if (interfaceC1778670wHG == 0) {
            KryptonLLog.i("KryptonViewAdaptor", "surface view should not be null");
            return null;
        }
        final KryptonViewAdaptor kryptonViewAdaptor = new KryptonViewAdaptor(surfaceScaleMode);
        kryptonViewAdaptor.LIZIZ = new WeakReference<>(interfaceC1778670wHG);
        kryptonViewAdaptor.LIZJ = new PlatformCanvasView();
        android.view.SurfaceHolder holder = interfaceC1778670wHG.getHolder();
        SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0wHE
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

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                synchronized (this.a) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("surfaceDestroyed, holder: ");
                    sb.append(surfaceHolder);
                    KryptonLLog.i("KryptonViewAdaptor", StringBuilderCache.release(sb));
                    this.a.LIZJ.LJFF();
                    this.a.LIZLLL = 0L;
                }
            }

            public final void LIZ(SurfaceHolder surfaceHolder) {
                synchronized (this.a) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("surfaceCreated, holder: ");
                    sb.append(surfaceHolder);
                    sb.append(" with surface mode: ");
                    sb.append(this.a.LIZ.value);
                    KryptonLLog.i("KryptonViewAdaptor", StringBuilderCache.release(sb));
                    KryptonViewAdaptor kryptonViewAdaptor2 = this.a;
                    kryptonViewAdaptor2.LIZLLL = kryptonViewAdaptor2.nativeCreateSurface(surfaceHolder.getSurface());
                    InterfaceC1778670wHG interfaceC1778670wHG2 = this.a.LIZIZ.get();
                    if (interfaceC1778670wHG2 != null) {
                        KryptonViewAdaptor kryptonViewAdaptor3 = this.a;
                        kryptonViewAdaptor3.LIZJ.LIZLLL(kryptonViewAdaptor3.LIZLLL, interfaceC1778670wHG2.getWidth(), interfaceC1778670wHG2.getHeight(), this.a.LIZ);
                    }
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                synchronized (this.a) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("surfaceChanged, holder: ");
                    sb.append(surfaceHolder);
                    sb.append(", format: ");
                    sb.append(i);
                    sb.append(", width: ");
                    sb.append(i2);
                    sb.append(", height:");
                    sb.append(i3);
                    KryptonLLog.i("KryptonViewAdaptor", StringBuilderCache.release(sb));
                    KryptonViewAdaptor kryptonViewAdaptor2 = this.a;
                    kryptonViewAdaptor2.LIZJ.LIZLLL(kryptonViewAdaptor2.LIZLLL, i2, i3, kryptonViewAdaptor2.LIZ);
                }
            }
        };
        CallbackContextCarrier.captureAndSet(callback);
        holder.addCallback(callback);
        interfaceC1778670wHG.LIZ(new View.OnTouchListener() { // from class: X.0wHF
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 0 && view != null && view.getParent() != null) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                }
                int width = interfaceC1778670wHG.getWidth();
                int height = interfaceC1778670wHG.getHeight();
                kryptonViewAdaptor.LIZJ.LIZ(motionEvent, new Rect(0, 0, width, height), new Rect(0, 0, width, height));
                return true;
            }
        });
        return kryptonViewAdaptor;
    }

    public void setup(String str, KryptonApp kryptonApp) {
        InterfaceC1778670wHG interfaceC1778670wHG = this.LIZIZ.get();
        if (interfaceC1778670wHG == null) {
            KryptonLLog.e("KryptonViewAdaptor", "ignore setup, surfaceView has been released");
            return;
        }
        this.LIZJ.LJI(str, kryptonApp, interfaceC1778670wHG.getDensity(), interfaceC1778670wHG.getWidth(), interfaceC1778670wHG.getHeight());
        Surface surface = interfaceC1778670wHG.getHolder().getSurface();
        synchronized (this) {
            if (this.LIZLLL == 0 && surface != null && surface.isValid()) {
                KryptonLLog.i("KryptonViewAdaptor", "create surface for surfaceCreated event missed.");
                this.LIZLLL = nativeCreateSurface(surface);
            }
            this.LIZJ.LIZLLL(this.LIZLLL, interfaceC1778670wHG.getWidth(), interfaceC1778670wHG.getHeight(), this.LIZ);
        }
    }
}
