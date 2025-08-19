package com.bytedance.skity.graphics;

import X.C848500XAf;
import X.C848520XAh;
import X.InterfaceC1280150jJC;
import android.graphics.Matrix;
import com.bytedance.skity.gc.NativeObjectCollector;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class Shader implements InterfaceC1280150jJC {
    public static final C848500XAf Companion = new C848500XAf();
    public Matrix localMatrix;
    public final long nativePtr;

    @JvmStatic
    public static final Shader createLinearGradient(float f, float f2, float f3, float f4, int[] iArr, float[] fArr, TileMode tileMode) {
        Companion.getClass();
        return C848500XAf.LIZ(f, f2, f3, f4, iArr, fArr, tileMode);
    }

    @JvmStatic
    public static final native long nativeCreateLinearGradient(float f, float f2, float f3, float f4, int[] iArr, float[] fArr, int i);

    private final native void nativeSetLocalMatrix(long j, float[] fArr);

    public void markInvalid() {
    }

    public final Matrix getLocalMatrix() {
        return this.localMatrix;
    }

    @Override // X.InterfaceC1280150jJC
    public long getNativePtr() {
        return this.nativePtr;
    }

    static {
        int i = C848520XAh.LIZ;
    }

    public Shader(long j) {
        this.nativePtr = j;
        NativeObjectCollector.INSTANCE.registerNativeObject(this);
        this.localMatrix = new Matrix();
    }

    public final void setLocalMatrix(Matrix value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!Intrinsics.areEqual(this.localMatrix, value)) {
            this.localMatrix = value;
            float[] fArr = new float[9];
            value.getValues(fArr);
            nativeSetLocalMatrix(getNativePtr(), fArr);
        }
    }

    @JvmStatic
    public static final Shader createLinearGradient(float f, float f2, float f3, float f4, int i, int i2) {
        Companion.getClass();
        return C848500XAf.LIZ(f, f2, f3, f4, new int[]{i, i2}, null, TileMode.CLAMP);
    }
}
