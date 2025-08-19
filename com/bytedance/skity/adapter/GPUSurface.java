package com.bytedance.skity.adapter;

import X.C848520XAh;
import X.InterfaceC1280150jJC;
import android.view.Surface;
import com.bytedance.skity.gc.NativeObjectCollector;
import com.bytedance.skity.graphics.Canvas;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class GPUSurface implements InterfaceC1280150jJC {
    public final Surface a;
    public final long b;
    public boolean c;
    public Canvas d;

    @JvmStatic
    public static final native long nativeCreate(Surface surface, int i, int i2);

    private final native long nativeLockCanvas(long j);

    private final native void nativeOnSizeChanged(long j, int i, int i2);

    private final native void nativeOnSurfaceDestroyed(long j);

    private final native void nativeUnLockAndPost(long j, long j2);

    static {
        int i = C848520XAh.LIZ;
    }

    @Override // X.InterfaceC1280150jJC
    public final long getNativePtr() {
        return this.b;
    }

    public final Canvas LIZ() {
        if (this.c) {
            return null;
        }
        long jNativeLockCanvas = nativeLockCanvas(this.b);
        if (jNativeLockCanvas == 0) {
            return null;
        }
        Canvas canvas = new Canvas(jNativeLockCanvas);
        this.d = canvas;
        this.c = true;
        return canvas;
    }

    public final void LIZJ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.c || !Intrinsics.areEqual(canvas, this.d)) {
            return;
        }
        nativeUnLockAndPost(this.b, canvas.getNativePtr());
        canvas.markInvalid();
        this.d = null;
        this.c = false;
    }

    public final void LIZIZ(int i, int i2) {
        this.d = null;
        this.c = false;
        nativeOnSizeChanged(this.b, i, i2);
    }

    public GPUSurface(Surface surface, int i, int i2) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.a = surface;
        this.b = nativeCreate(surface, i, i2);
        NativeObjectCollector.INSTANCE.registerNativeObject(this);
    }
}
