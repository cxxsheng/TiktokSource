package com.bytedance.skity.graphics;

import X.C0XBE;
import X.C848520XAh;
import X.InterfaceC1280150jJC;
import android.graphics.Rect;
import android.graphics.RectF;
import com.bytedance.skity.gc.NativeObjectCollector;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class Canvas implements InterfaceC1280150jJC {
    public static final C0XBE Companion = new Object() { // from class: X.0XBE
    };
    public final long nativePtr;

    private final native void nativeClipPath(long j, long j2, int i);

    private final native void nativeDrawColor(long j, int i, int i2);

    private final native void nativeDrawImage(long j, long j2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, long j3);

    private final native void nativeDrawPath(long j, long j2, long j3);

    private final native void nativeDrawRect(long j, float f, float f2, float f3, float f4, long j2);

    private final native void nativeDrawRoundRect(long j, float f, float f2, float f3, float f4, float f5, float f6, long j2);

    private final native void nativeMarkInvalid(long j);

    private final native void nativeRestore(long j);

    private final native void nativeRestoreToCount(long j, int i);

    private final native void nativeRotate(long j, float f);

    private final native void nativeRotateAt(long j, float f, float f2, float f3);

    private final native int nativeSave(long j);

    private final native void nativeScale(long j, float f, float f2);

    private final native void nativeTranslate(long j, float f, float f2);

    @Override // X.InterfaceC1280150jJC
    public long getNativePtr() {
        return this.nativePtr;
    }

    public void markInvalid() {
        nativeMarkInvalid(getNativePtr());
    }

    public final void restore() {
        nativeRestore(getNativePtr());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0XBE] */
    static {
        int i = C848520XAh.LIZ;
    }

    public final void clear() {
        nativeDrawColor(getNativePtr(), 0, BlendMode.Clear.ordinal());
    }

    public final int save() {
        return nativeSave(getNativePtr());
    }

    public final void restoreToCount(int i) {
        nativeRestoreToCount(getNativePtr(), i);
    }

    public final void rotate(float f) {
        nativeRotate(getNativePtr(), f);
    }

    public Canvas(long j) {
        this.nativePtr = j;
        NativeObjectCollector.INSTANCE.registerNativeObject(this);
    }

    public final void scale(float f, float f2) {
        nativeScale(getNativePtr(), f, f2);
    }

    public final void translate(float f, float f2) {
        nativeTranslate(getNativePtr(), f, f2);
    }

    public final void clipPath(Path path, ClipOp op) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(op, "op");
        nativeClipPath(getNativePtr(), path.getNativePtr(), op.ordinal());
    }

    public final void drawColor(int i, BlendMode blendMode) {
        Intrinsics.checkNotNullParameter(blendMode, "blendMode");
        nativeDrawColor(getNativePtr(), i, blendMode.ordinal());
    }

    public final void drawPath(Path path, Paint paint) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(paint, "paint");
        nativeDrawPath(getNativePtr(), path.getNativePtr(), paint.getNativePtr());
    }

    public final void drawRect(RectF rect, Paint paint) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(paint, "paint");
        nativeDrawRect(getNativePtr(), rect.left, rect.top, rect.right, rect.bottom, paint.getNativePtr());
    }

    public final void drawRect(Rect rect, Paint paint) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(paint, "paint");
        nativeDrawRect(getNativePtr(), rect.left, rect.top, rect.right, rect.bottom, paint.getNativePtr());
    }

    public final void rotate(float f, float f2, float f3) {
        nativeRotateAt(getNativePtr(), f, f2, f3);
    }

    public final void drawImage(Image image, Rect rect, Rect dst, Paint paint) {
        RectF rectF;
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(dst, "dst");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (rect != null) {
            rectF = new RectF(rect);
        } else {
            rectF = null;
        }
        drawImage(image, rectF, new RectF(dst), paint);
    }

    public final void drawRoundRect(RectF rect, float f, float f2, Paint paint) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(paint, "paint");
        nativeDrawRoundRect(getNativePtr(), rect.left, rect.top, rect.right, rect.bottom, f, f2, paint.getNativePtr());
    }

    public final void drawImage(Image image, RectF rectF, RectF dst, Paint paint) {
        RectF rectF2 = rectF;
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(dst, "dst");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (rectF2 == null) {
            rectF2 = new RectF(0.0f, 0.0f, image.getWidth(), image.getHeight());
        }
        if (!rectF2.isEmpty() && !dst.isEmpty()) {
            nativeDrawImage(getNativePtr(), image.getNativePtr(), rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, dst.left, dst.top, dst.right, dst.bottom, paint.getNativePtr());
        }
    }

    public final void drawRoundRect(Rect rect, float f, float f2, Paint paint) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(paint, "paint");
        nativeDrawRoundRect(getNativePtr(), rect.left, rect.top, rect.right, rect.bottom, f, f2, paint.getNativePtr());
    }
}
