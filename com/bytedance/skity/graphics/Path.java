package com.bytedance.skity.graphics;

import X.C848520XAh;
import X.C848930XBw;
import X.InterfaceC1280150jJC;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.skity.gc.NativeObjectCollector;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class Path implements InterfaceC1280150jJC {
    public static final C848930XBw Companion = new Object() { // from class: X.0XBw
    };
    public FillType fillType;
    public final long nativePtr;

    private final native void nativeAddPath(long j, long j2);

    private final native void nativeAddRect(long j, float f, float f2, float f3, float f4, int i);

    private final native void nativeClose(long j);

    @JvmStatic
    public static final native long nativeCreate();

    private final native void nativeCubicTo(long j, float f, float f2, float f3, float f4, float f5, float f6);

    private final native RectF nativeGetBounds(long j);

    private final native void nativeLineTo(long j, float f, float f2);

    private final native void nativeMoveTo(long j, float f, float f2);

    private final native void nativeQuadTo(long j, float f, float f2, float f3, float f4);

    private final native void nativeRCubicTo(long j, float f, float f2, float f3, float f4, float f5, float f6);

    private final native void nativeRLineTo(long j, float f, float f2);

    private final native void nativeRMoveTo(long j, float f, float f2);

    private final native void nativeRQuadTo(long j, float f, float f2, float f3, float f4);

    private final native void nativeSetFillType(long j, int i);

    private final native void nativeTransform(long j, float[] fArr);

    public void markInvalid() {
    }

    public final FillType getFillType() {
        return this.fillType;
    }

    @Override // X.InterfaceC1280150jJC
    public long getNativePtr() {
        return this.nativePtr;
    }

    public final void close() {
        nativeClose(getNativePtr());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0XBw] */
    static {
        int i = C848520XAh.LIZ;
    }

    public final RectF getBounds() {
        RectF rectFNativeGetBounds = nativeGetBounds(getNativePtr());
        if (rectFNativeGetBounds == null) {
            return new RectF();
        }
        return rectFNativeGetBounds;
    }

    public Path() {
        Companion.getClass();
        this.nativePtr = nativeCreate();
        NativeObjectCollector.INSTANCE.registerNativeObject(this);
        this.fillType = FillType.Winding;
    }

    public final void addPath(Path src) {
        Intrinsics.checkNotNullParameter(src, "src");
        nativeAddPath(getNativePtr(), src.getNativePtr());
    }

    public final void setFillType(FillType value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.fillType != value) {
            this.fillType = value;
            nativeSetFillType(getNativePtr(), value.ordinal());
        }
    }

    public final Path transform(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        nativeTransform(getNativePtr(), fArr);
        return this;
    }

    public final void lineTo(float f, float f2) {
        nativeLineTo(getNativePtr(), f, f2);
    }

    public final void moveTo(float f, float f2) {
        nativeMoveTo(getNativePtr(), f, f2);
    }

    public final void rLineTo(float f, float f2) {
        nativeRLineTo(getNativePtr(), f, f2);
    }

    public final void rMoveTo(float f, float f2) {
        nativeRMoveTo(getNativePtr(), f, f2);
    }

    public final void quadTo(float f, float f2, float f3, float f4) {
        nativeQuadTo(getNativePtr(), f, f2, f3, f4);
    }

    public final void rQuadTo(float f, float f2, float f3, float f4) {
        nativeRQuadTo(getNativePtr(), f, f2, f3, f4);
    }

    public final void addRect(float f, float f2, float f3, float f4, Direction direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        nativeAddRect(getNativePtr(), f, f2, f3, f4, direction.ordinal());
    }

    public final void cubicTo(float f, float f2, float f3, float f4, float f5, float f6) {
        nativeCubicTo(getNativePtr(), f, f2, f3, f4, f5, f6);
    }

    public final void rCubicTo(float f, float f2, float f3, float f4, float f5, float f6) {
        nativeRCubicTo(getNativePtr(), f, f2, f3, f4, f5, f6);
    }
}
