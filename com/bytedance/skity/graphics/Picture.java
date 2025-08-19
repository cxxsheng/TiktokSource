package com.bytedance.skity.graphics;

import X.C0XB2;
import X.C848520XAh;
import X.InterfaceC1280150jJC;
import com.bytedance.skity.gc.NativeObjectCollector;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class Picture implements InterfaceC1280150jJC {
    public static final C0XB2 Companion = new Object() { // from class: X.0XB2
    };
    public final long nativePtr;

    private final native void nativeDraw(long j, long j2);

    private final native void nativeMarkInvalid(long j);

    @Override // X.InterfaceC1280150jJC
    public long getNativePtr() {
        return this.nativePtr;
    }

    public void markInvalid() {
        nativeMarkInvalid(getNativePtr());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0XB2] */
    static {
        int i = C848520XAh.LIZ;
    }

    public Picture(long j) {
        this.nativePtr = j;
        NativeObjectCollector.INSTANCE.registerNativeObject(this);
    }

    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        nativeDraw(getNativePtr(), canvas.getNativePtr());
    }
}
