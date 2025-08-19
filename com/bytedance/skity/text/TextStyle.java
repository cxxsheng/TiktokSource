package com.bytedance.skity.text;

import X.C0XBG;
import X.C848520XAh;
import X.InterfaceC1280150jJC;
import com.bytedance.skity.gc.NativeObjectCollector;
import kotlin.jvm.JvmStatic;

/* loaded from: classes14.dex */
public final class TextStyle implements InterfaceC1280150jJC {
    public static final C0XBG Companion = new Object() { // from class: X.0XBG
    };
    public final float letterSpacing;
    public final long nativePtr;

    @JvmStatic
    public static final native long nativeCreate(float f);

    public void markInvalid() {
    }

    @Override // X.InterfaceC1280150jJC
    public long getNativePtr() {
        return this.nativePtr;
    }

    public TextStyle() {
        this(0.0f);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0XBG] */
    static {
        int i = C848520XAh.LIZ;
    }

    public TextStyle(float f) {
        this.letterSpacing = f;
        Companion.getClass();
        this.nativePtr = nativeCreate(f);
        NativeObjectCollector.INSTANCE.registerNativeObject(this);
    }
}
