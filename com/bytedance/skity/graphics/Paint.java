package com.bytedance.skity.graphics;

import X.C848510XAg;
import X.C848520XAh;
import X.InterfaceC1280150jJC;
import android.graphics.Color;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import com.bytedance.skity.gc.NativeObjectCollector;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class Paint implements InterfaceC1280150jJC, Cloneable {
    public static final C848510XAg Companion = new Object() { // from class: X.0XAg
    };
    public BlendMode blendMode;
    public int color;
    public String mTypeface;
    public final long nativePtr;
    public Shader shader;
    public StrokeCap strokeCap;
    public int strokeColor;
    public StrokeJoin strokeJoin;
    public float strokeMiter;
    public float strokeWidth;
    public Style style;
    public float textSize;

    @JvmStatic
    public static final native long nativeCreate();

    private final native void nativeSetBlendMode(long j, int i);

    private final native void nativeSetColor(long j, int i);

    private final native void nativeSetShader(long j, long j2);

    private final native void nativeSetStrokeCap(long j, int i);

    private final native void nativeSetStrokeColor(long j, int i);

    private final native void nativeSetStrokeJoin(long j, int i);

    private final native void nativeSetStrokeMiter(long j, float f);

    private final native void nativeSetStrokeWidth(long j, float f);

    private final native void nativeSetStyle(long j, int i);

    private final native void nativeSetTextSize(long j, float f);

    private final native boolean nativeSetTypeface(long j, String str);

    public void markInvalid() {
    }

    public final BlendMode getBlendMode() {
        return this.blendMode;
    }

    public final int getColor() {
        return this.color;
    }

    @Override // X.InterfaceC1280150jJC
    public long getNativePtr() {
        return this.nativePtr;
    }

    public final Shader getShader() {
        return this.shader;
    }

    public final StrokeCap getStrokeCap() {
        return this.strokeCap;
    }

    public final int getStrokeColor() {
        return this.strokeColor;
    }

    public final StrokeJoin getStrokeJoin() {
        return this.strokeJoin;
    }

    public final float getStrokeMiter() {
        return this.strokeMiter;
    }

    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    public final Style getStyle() {
        return this.style;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    public final String getTypeface() {
        return this.mTypeface;
    }

    public final int getAlpha() {
        return Color.alpha(this.color);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0XAg] */
    static {
        int i = C848520XAh.LIZ;
    }

    public Paint() {
        Companion.getClass();
        this.nativePtr = nativeCreate();
        NativeObjectCollector.INSTANCE.registerNativeObject(this);
        this.style = Style.Fill;
        this.strokeWidth = 1.0f;
        this.strokeCap = StrokeCap.Butt;
        this.strokeJoin = StrokeJoin.Miter;
        this.strokeMiter = 4.0f;
        this.color = ViewCompat.MEASURED_STATE_MASK;
        this.strokeColor = ViewCompat.MEASURED_STATE_MASK;
        this.blendMode = BlendMode.SrcOver;
        this.textSize = 14.0f;
    }

    public Object clone() {
        Paint paint = new Paint();
        paint.setStyle(this.style);
        paint.setStrokeWidth(this.strokeWidth);
        paint.setStrokeCap(this.strokeCap);
        paint.setStrokeJoin(this.strokeJoin);
        paint.setStrokeMiter(this.strokeMiter);
        paint.setColor(this.color);
        paint.setStrokeColor(this.strokeColor);
        paint.setBlendMode(this.blendMode);
        paint.setTextSize(this.textSize);
        paint.setShader(this.shader);
        paint.mTypeface = this.mTypeface;
        return paint;
    }

    public final void setAlpha(int i) {
        setColor(ColorUtils.setAlphaComponent(this.color, i));
    }

    public final void setStrokeColor(int i) {
        if (this.strokeColor != i) {
            this.strokeColor = i;
            nativeSetStrokeColor(getNativePtr(), i);
        }
    }

    public final void setStrokeMiter(float f) {
        if (this.strokeMiter != f) {
            this.strokeMiter = f;
            nativeSetStrokeMiter(getNativePtr(), f);
        }
    }

    public final void setStrokeWidth(float f) {
        if (this.strokeWidth != f) {
            this.strokeWidth = f;
            nativeSetStrokeWidth(getNativePtr(), f);
        }
    }

    public final void setTextSize(float f) {
        if (this.textSize != f) {
            this.textSize = f;
            nativeSetTextSize(getNativePtr(), f);
        }
    }

    public final boolean setTypeface(String typeface) {
        Intrinsics.checkNotNullParameter(typeface, "typeface");
        return nativeSetTypeface(getNativePtr(), typeface);
    }

    public final void setBlendMode(BlendMode value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.blendMode != value) {
            this.blendMode = value;
            nativeSetBlendMode(getNativePtr(), value.ordinal());
        }
    }

    public final void setColor(int i) {
        if (this.color != i) {
            this.color = i;
            setStrokeColor(i);
            nativeSetColor(getNativePtr(), i);
        }
    }

    public final void setShader(Shader shader) {
        long nativePtr;
        if (!Intrinsics.areEqual(this.shader, shader)) {
            this.shader = shader;
            long nativePtr2 = getNativePtr();
            if (shader != null) {
                nativePtr = shader.getNativePtr();
            } else {
                nativePtr = 0;
            }
            nativeSetShader(nativePtr2, nativePtr);
        }
    }

    public final void setStrokeCap(StrokeCap value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.strokeCap != value) {
            this.strokeCap = value;
            nativeSetStrokeCap(getNativePtr(), value.ordinal());
        }
    }

    public final void setStrokeJoin(StrokeJoin value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.strokeJoin != value) {
            this.strokeJoin = value;
            nativeSetStrokeJoin(getNativePtr(), value.ordinal());
        }
    }

    public final void setStyle(Style value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.style != value) {
            this.style = value;
            nativeSetStyle(getNativePtr(), value.ordinal());
        }
    }
}
