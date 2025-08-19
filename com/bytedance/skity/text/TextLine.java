package com.bytedance.skity.text;

import X.C0XBO;
import X.C848520XAh;
import X.InterfaceC1280150jJC;
import com.bytedance.skity.gc.NativeObjectCollector;
import com.bytedance.skity.graphics.Canvas;
import com.bytedance.skity.graphics.Paint;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TextLine implements InterfaceC1280150jJC {
    public static final C0XBO Companion = new C0XBO();
    public final LineMetrics metrics;
    public final long nativePtr;

    @JvmStatic
    public static final TextLine createLine(String str, Paint paint, TextStyle textStyle) {
        Companion.getClass();
        return C0XBO.LIZ(str, paint, textStyle);
    }

    @JvmStatic
    public static final native long nativeCreateLine(String str, long j, long j2);

    private final native void nativeDraw(long j, long j2, float f, float f2, long j3, boolean z);

    private final native LineMetrics nativeGetMetrics(long j);

    public void markInvalid() {
    }

    public final LineMetrics getMetrics() {
        return this.metrics;
    }

    @Override // X.InterfaceC1280150jJC
    public long getNativePtr() {
        return this.nativePtr;
    }

    public final float getAscent() {
        return this.metrics.getAscent();
    }

    public final float getBaseline() {
        return this.metrics.getBaseline();
    }

    public final float getDescent() {
        return this.metrics.getDescent();
    }

    public final float getHeight() {
        return this.metrics.getHeight();
    }

    public final float getWidth() {
        return this.metrics.getWidth();
    }

    static {
        int i = C848520XAh.LIZ;
    }

    public TextLine(long j) {
        this.nativePtr = j;
        NativeObjectCollector.INSTANCE.registerNativeObject(this);
        this.metrics = nativeGetMetrics(getNativePtr());
    }

    @JvmStatic
    public static final TextLine createLine(String string, Paint paint) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(paint, "paint");
        return C0XBO.LIZ(string, paint, null);
    }

    public final void draw(Canvas canvas, float f, float f2, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        draw(canvas, f, f2, paint, false);
    }

    public final void draw(Canvas canvas, float f, float f2, Paint paint, boolean z) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        nativeDraw(getNativePtr(), canvas.getNativePtr(), f, f2, paint.getNativePtr(), z);
    }
}
