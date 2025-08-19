package com.bytedance.skity.graphics;

import X.C0XBH;
import X.C848520XAh;
import X.InterfaceC1280150jJC;
import android.graphics.Bitmap;
import com.bytedance.skity.gc.NativeObjectCollector;
import kotlin.jvm.JvmStatic;

/* loaded from: classes14.dex */
public final class Image implements InterfaceC1280150jJC {
    public static final C0XBH Companion = new C0XBH();
    public final int byteCount;
    public final long nativePtr;

    @JvmStatic
    public static final Image createFromBitmap(Bitmap bitmap) {
        Companion.getClass();
        return C0XBH.LIZ(bitmap);
    }

    @JvmStatic
    public static final native long nativeCreateFromBitmap(Bitmap bitmap);

    private final native int nativeGetHeight(long j);

    private final native int nativeGetWidth(long j);

    private final native void nativeMarkInvalid(long j);

    public final int getByteCount() {
        return this.byteCount;
    }

    @Override // X.InterfaceC1280150jJC
    public long getNativePtr() {
        return this.nativePtr;
    }

    public void markInvalid() {
        nativeMarkInvalid(getNativePtr());
    }

    static {
        int i = C848520XAh.LIZ;
    }

    public final int getHeight() {
        return nativeGetHeight(getNativePtr());
    }

    public final int getWidth() {
        return nativeGetWidth(getNativePtr());
    }

    public Image(long j, int i) {
        this.nativePtr = j;
        this.byteCount = i;
        NativeObjectCollector.INSTANCE.registerNativeObject(this);
    }
}
