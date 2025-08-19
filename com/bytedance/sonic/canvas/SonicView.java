package com.bytedance.sonic.canvas;

import X.C1792020wcn;
import X.C1792050wcq;
import X.C1792090wcu;
import X.InterfaceC1792010wcm;
import X.ViewOnTouchListenerC1791990wck;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicView {
    public static final Companion Companion = new Companion();
    public Runnable LIZ;
    public final ViewOnTouchListenerC1791990wck LIZIZ;
    public final View LIZJ;

    private final native void nativeCancelOnContentDrawing(long j);

    private final native long nativeGetId(long j);

    public final native void nativeDestroy(long j);

    public final native void nativeOnTouch(long j, int i, int i2, int i3, ByteBuffer byteBuffer);

    public final native void nativeSetCastScreenPreferredFramePerSecond(long j, int i);

    public final native void nativeSetOnContentDrawing(long j);

    public final native void nativeSetOnFrameSurface(long j, Surface surface);

    public final native void nativeSurfaceChanged(long j, int i, int i2);

    public final native void nativeSurfaceCreated(long j, Surface surface);

    public final native void nativeSurfaceDestroyed(long j);

    public final View getView() {
        return this.LIZJ;
    }

    public final String getId() {
        return String.valueOf(nativeGetId(this.LIZIZ.c));
    }

    public final void setCastScreenPreferredFramePerSecond(int i) {
        if (i <= 0) {
            return;
        }
        ViewOnTouchListenerC1791990wck viewOnTouchListenerC1791990wck = this.LIZIZ;
        synchronized (viewOnTouchListenerC1791990wck) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SonicView::delegate::setCastScreenPreferredFramePerSecond fps: ");
            sb.append(i);
            sb.append(", mNative: ");
            sb.append(viewOnTouchListenerC1791990wck.c);
            C1792090wcu.LIZIZ("SonicOnFrameSurface", StringBuilderCache.release(sb));
            long j = viewOnTouchListenerC1791990wck.c;
            if (j != 0) {
                viewOnTouchListenerC1791990wck.d.nativeSetCastScreenPreferredFramePerSecond(j, i);
            }
        }
    }

    public final synchronized void setPaintListener(Runnable runnable) {
        synchronized (this) {
            long j = this.LIZIZ.c;
            if (j != 0) {
                if (runnable == null) {
                    nativeCancelOnContentDrawing(j);
                } else {
                    nativeSetOnContentDrawing(j);
                }
            }
            this.LIZ = runnable;
        }
    }

    public final void setOnFrameSurface(Surface surface) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SonicView::setOnFrameSurface is null: ");
        boolean z2 = true;
        if (surface == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1792090wcu.LIZIZ("SonicOnFrameSurface", StringBuilderCache.release(sb));
        ViewOnTouchListenerC1791990wck viewOnTouchListenerC1791990wck = this.LIZIZ;
        synchronized (viewOnTouchListenerC1791990wck) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SonicView::delegate::setOnFrameSurface is null: ");
            if (surface != null) {
                z2 = false;
            }
            sb2.append(z2);
            C1792090wcu.LIZIZ("SonicOnFrameSurface", StringBuilderCache.release(sb2));
            long j = viewOnTouchListenerC1791990wck.c;
            if (j != 0) {
                viewOnTouchListenerC1791990wck.d.nativeSetOnFrameSurface(j, surface);
            }
        }
    }

    public static final class Companion {
        public static SonicView LIZ(TextureView textureView, boolean z) {
            Intrinsics.checkNotNullParameter(textureView, "textureView");
            return new SonicView(textureView, new C1792050wcq(textureView), z);
        }

        public static SonicView fromSurfaceView$default(Companion companion, SurfaceView surfaceView, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = true;
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
            return new SonicView(surfaceView, new C1792020wcn(surfaceView), z);
        }
    }

    public final void onTouch(View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        this.LIZIZ.onTouch(view, motionEvent);
    }

    public SonicView(View view, InterfaceC1792010wcm interfaceC1792010wcm, boolean z) {
        this.LIZJ = view;
        this.LIZIZ = new ViewOnTouchListenerC1791990wck(this, z, interfaceC1792010wcm);
    }
}
